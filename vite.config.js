import { readFileSync } from "node:fs";
import { dirname, resolve } from "node:path";
import { fileURLToPath } from "node:url";
import base44 from "@base44/vite-plugin";
import { cloudflare } from "@cloudflare/vite-plugin";
import { nitro } from "nitro/vite";
import { tanstackStart } from "@tanstack/react-start/plugin/vite";
import react from "@vitejs/plugin-react";
import { defineConfig } from "vite";

const isVercel = process.env.VERCEL === "1" || process.env.VERCEL === "true";
const projectRoot = dirname(fileURLToPath(import.meta.url));

// Every runtime dependency is bundled at startup, for the browser and the SSR server: one first imported
// mid-session makes Vite re-bundle, and a page rendered meanwhile on the server loads a second React.
// Not listed: React itself, the TanStack Start/Router framework (its plugin bundles it) and build-time plugins.
const NOT_PREBUNDLED = new Set(["react", "react-dom", "@base44/vite-plugin", "@tanstack/react-start", "@tanstack/react-router", "@tanstack/react-router-ssr-query", "tailwindcss-animate"]);
const { dependencies } = JSON.parse(readFileSync(new URL("./package.json", import.meta.url), "utf8"));
// The SDK's realtime transports: not direct dependencies, but app code importing one would otherwise be a new one.
const SDK_TRANSPORTS = ["partysocket", "socket.io-client"];
const PREBUNDLE = [...Object.keys(dependencies).filter((name) => !NOT_PREBUNDLED.has(name)), ...SDK_TRANSPORTS];
// In dev the browser otherwise fetches the router as ~100 separate files after the load event, delaying hydration
// by seconds behind the preview proxy. Browser only, and every browser entry point of the router, so one copy loads
// (templates/tests/tanstack-dev-router checks it).
const BROWSER_PREBUNDLE = [
  "@tanstack/react-router", "@tanstack/react-router/ssr/client", "@tanstack/router-core", "@tanstack/router-core/isServer",
  "@tanstack/router-core/ssr/client",
  "@tanstack/router-core/scroll-restoration-script", "@tanstack/history", "@tanstack/start-fn-stubs",
  "seroval", "seroval-plugins/web", "cookie-es",
];

const vercelAliases = new Map([
  ["@/lib/auth-middleware", resolve(projectRoot, "src/lib/auth-middleware.vercel.js")],
  ["@/lib/error-capture.server", resolve(projectRoot, "src/lib/error-capture.vercel.js")],
]);
const vercelAdapter = {
  name: "orvale-vercel-adapter",
  enforce: "pre",
  resolveId(source) {
    if (!isVercel) return null;
    const normalizedSource = source.replaceAll("\\", "/");
    const directMatch = vercelAliases.get(source);
    if (directMatch) return directMatch;

    for (const [moduleName, replacement] of vercelAliases) {
      const sourceSuffix = moduleName.slice(1);
      if (
        normalizedSource.endsWith(sourceSuffix) ||
        normalizedSource.endsWith(`${sourceSuffix}.js`)
      ) {
        return replacement;
      }
    }

    return null;
  },
};

export default defineConfig({
  define: {
    "import.meta.env.VITE_ORVALE_VERCEL_DEPLOYMENT": JSON.stringify(isVercel ? "true" : "false"),
  },
  server: {
    watch: {
      ignored: ["**/.git/**", "**/.vercel/**", "**/dist/**", "**/node_modules/**"],
    },
  },
  optimizeDeps: { include: [...PREBUNDLE, ...BROWSER_PREBUNDLE] },
  environments: {
    ssr: {
      optimizeDeps: { include: PREBUNDLE },
      // Server-only source maps are never served. Without their sources, the app's code isn't copied into them.
      // The browser build gets none.
      build: { sourcemap: true, rolldownOptions: { output: { sourcemapExcludeSources: true } } },
    },
  },
  plugins: [
    ...(isVercel ? [vercelAdapter] : []),
    base44({
      hmrNotifier: true,
      navigationNotifier: true,
      analyticsTracker: true,
      visualEditAgent: true,
    }),
    // No inspector: a restarted dev server would race the old one for port 9229 and crash.
    ...(!isVercel ? [cloudflare({ viteEnvironment: { name: "ssr" }, inspectorPort: false })] : []),
    tanstackStart({ srcDirectory: "src" }),
    ...(isVercel ? [nitro()] : []),
    react(),
  ],
});
