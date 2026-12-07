import { createServerFn } from "@tanstack/react-start";
import { z } from "zod";

const ARCH_ORDER = { arm64: 0, arm32: 1, universal: 2 };
const isLocalPreview = import.meta.env.DEV && !import.meta.env.VITE_BASE44_APP_BASE_URL;
const PREVIEW_PRODUCTS = [
  {
    id: "preview-orvale-play",
    name: "Orvale Play",
    slug: "orvale-play",
    tagline: "Live TV for Android. No sign-up, no subscription, no clutter.",
    description:
      "Open Orvale Play, pick a channel, and press play. Browse news, sports, movies and music in one focused Android app.",
    highlights: "No sign-up required\nSimple one-tap playback\nAndroid 8.0 and newer",
    platform: "Android 8.0+",
    status: "live",
    link: "/download",
    sort_order: 0,
    is_featured: true,
  },
];
const PROVIDED_APK_RELEASE = {
  id: "provided-orvale-play-debug",
  arch: "universal",
  version: "debug",
  version_label: "Debug build",
  file_size: "22.7 MB",
  sha256: "ECDF64E4DD00B6F7431962E85000752A0BA12F5C81996BF3DBECD55527F2A9BC",
  download_url: "/orvale-play-debug.apk",
};

if (isLocalPreview) {
  console.info("[local preview] Base44 is not configured; showing a preview product and APK.");
}

function versionValue(version) {
  return String(version || "")
    .split(".")
    .reduce((total, part) => total * 1000 + (parseInt(part, 10) || 0), 0);
}

export const listReleases = createServerFn({ method: "GET" }).handler(async ({ context }) => {
  if (isLocalPreview) return [PROVIDED_APK_RELEASE];

  const page = await context.getBase44().entities.Release.list({ limit: 100 });
  const items = page?.items ?? (Array.isArray(page) ? page : []);
  const includesProvidedApk = items.some(
    (release) => release.download_url === PROVIDED_APK_RELEASE.download_url,
  );
  const releases = includesProvidedApk ? items : [...items, PROVIDED_APK_RELEASE];

  return releases.sort(
    (a, b) =>
      versionValue(b.version) - versionValue(a.version) ||
      (ARCH_ORDER[a.arch] ?? 9) - (ARCH_ORDER[b.arch] ?? 9),
  );
});

export const listProducts = createServerFn({ method: "GET" }).handler(async ({ context }) => {
  if (isLocalPreview) return PREVIEW_PRODUCTS;

  const page = await context.getBase44().entities.Product.list({ limit: 100 });
  const items = page?.items ?? (Array.isArray(page) ? page : []);

  return items.sort(
    (a, b) =>
      (a.sort_order ?? 0) - (b.sort_order ?? 0) ||
      String(a.name).localeCompare(String(b.name)),
  );
});

export const getProductBySlug = createServerFn({ method: "GET" })
  .validator(z.object({ slug: z.string() }))
  .handler(async ({ data, context }) => {
    if (isLocalPreview) {
      return PREVIEW_PRODUCTS.find((product) => product.slug === data.slug) ?? null;
    }

    const page = await context
      .getBase44()
      .entities.Product.filter({ slug: data.slug }, { limit: 1 });
    const items = page?.items ?? (Array.isArray(page) ? page : []);

    return items[0] ?? null;
  });