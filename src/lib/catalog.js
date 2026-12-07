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
    id: "orvale-play-latest",
    arch: "universal",
    version: "latest",
    version_label: "Latest build",
    file_name: "OrvalePlay.apk",
    file_size: "16.3 MB",
    sha256: "B9B7AB7E5D59E9F0033628740CF757D3CFBAA8C765CC119D05AD0835CE579DAD",
    download_url: "/orvale-play.apk",
  },
];

export function getProductBySlug(slug) {
  return PRODUCTS.find((product) => product.slug === slug) ?? null;
}
