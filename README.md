# Orvale — TanStack Start

A server-rendered Orvale site built with [TanStack Start](https://tanstack.com/start) (React 19, plain JavaScript). Product and release information is stored locally in `src/lib/catalog.js`; the site does not need a Base44 backend.

## Routes

| Route | File |
| --- | --- |
| `/` | `src/routes/index.jsx` |
| `/products` | `src/routes/products.index.jsx` |
| `/products/$slug` | `src/routes/products.$slug.jsx` |
| `/download` | `src/routes/download.jsx` |

## Run locally

```bash
npm ci
npm run dev
```

## Build and publish

```bash
npm run build         # -> dist/client (assets) + dist/server (the Worker)
```

There is no `index.html`: the HTML document is rendered on the server from `src/routes/__root.jsx`. The default build uses the [Cloudflare Vite plugin](https://developers.cloudflare.com/workers/vite-plugin/); Vercel builds use Nitro.

## Deploy on Vercel

The Vercel build uses Nitro and Vercel Functions for server rendering. Vercel sets `VERCEL` automatically; do not set it manually. The site uses local catalogue data, so it needs no Base44 project, API, or `VITE_BASE44_APP_ID` environment variable.

In Vercel, import `Md-Robin-Mia/Orvale` and deploy the `main` branch. Check `/`, `/products`, `/products/orvale-play`, and `/download` after deployment.

## How the pieces fit

- **Pages** are files in `src/routes/`. A route's `loader` runs on the server for a document request and in the browser for a client navigation; `Route.useLoaderData()` gives the component the resolved data.
- **Catalogue** data is stored in `src/lib/catalog.js` and rendered server-side with the pages.
- **Server-only code** lives in `*.server.js` files (TanStack refuses to bundle them for the browser).
- **Authentication and AI** are not used by this public marketing site.
- **Caching**: the platform caches only what a route opts into via `headers()` (`Cache-Control: public, s-maxage=…`). Everything else is served fresh.
