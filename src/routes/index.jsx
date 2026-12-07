import { createFileRoute } from "@tanstack/react-router";
import CompanyHero from "@/components/home/CompanyHero";
import ProductGrid from "@/components/home/ProductGrid";
import ValuesRow from "@/components/home/ValuesRow";
import PlaySpotlight from "@/components/home/PlaySpotlight";
import FeatureGrid from "@/components/home/FeatureGrid";
import AudienceStrip from "@/components/home/AudienceStrip";
import CtaBand from "@/components/home/CtaBand";
import { listProducts, listReleases } from "@/lib/server-fns";

export const Route = createFileRoute("/")({
  head: () => ({
    meta: [
      { title: "Orvale · Privacy apps for Android" },
      {
        name: "description",
        content:
          "Orvale builds focused Android apps. Orvale Play, our live TV app, streams news, sports and entertainment. Explore the products and download the latest APK.",
      },
    ],
  }),
  loader: async () => ({
    products: await listProducts(),
    releases: await listReleases(),
  }),
  component: Home,
});

function Home() {
  const { products, releases } = Route.useLoaderData();
  const list = Array.isArray(releases) ? releases : [];
  const version = list[0]?.version;

  return (
    <>
      <CompanyHero />
      <ProductGrid products={Array.isArray(products) ? products : []} />
      <ValuesRow />
      <PlaySpotlight version={version} />
      <FeatureGrid />
      <AudienceStrip />
      <CtaBand />
    </>
  );
}