export const PRODUCTS = [
  {
    id: "orvale-play",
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

export const RELEASES = [
  {
    id: "provided-orvale-play-debug",
    arch: "universal",
    version: "debug",
    version_label: "Debug build",
    file_size: "22.7 MB",
    sha256: "ECDF64E4DD00B6F7431962E85000752A0BA12F5C81996BF3DBECD55527F2A9BC",
    download_url: "/orvale-play-debug.apk",
  },
];

export function getProductBySlug(slug) {
  return PRODUCTS.find((product) => product.slug === slug) ?? null;
}
