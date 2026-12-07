import { createFileRoute } from "@tanstack/react-router";
import ProductCard from "@/components/products/ProductCard";
import { listProducts } from "@/lib/server-fns";

export const Route = createFileRoute("/products/")({
  head: () => ({
    meta: [
      { title: "Products | Orvale" },
      {
        name: "description",
        content: "Every Android product Orvale builds, starting with Orvale Play.",
      },
    ],
  }),
  loader: () => listProducts(),
  component: ProductsPage,
});

function ProductsPage() {
  const products = Route.useLoaderData();

  return (
    <>
      <section className="mx-auto max-w-6xl px-5 pb-10 pt-14 md:pt-20">
        <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent-ink">Products</p>
        <h1 className="mt-3 max-w-2xl font-heading text-4xl font-extrabold leading-[0.98] tracking-[-0.035em] text-foreground sm:text-5xl md:text-6xl">
          Everything Orvale makes
        </h1>
        <p className="mt-5 max-w-xl text-base leading-relaxed text-muted-foreground">
          One company, a short list of focused Android tools. Orvale Play is live today, and new
          products land here as they ship.
        </p>
      </section>

      <section className="mx-auto max-w-6xl px-5 pb-20">
        <div className="grid gap-5 sm:grid-cols-2 lg:grid-cols-3">
          {products.map((product) => (
            <ProductCard key={product.id} product={product} />
          ))}
          {products.length < 3 && (
            <div className="flex flex-col justify-center rounded-2xl border border-dashed border-border p-7">
              <p className="font-heading text-lg font-bold tracking-[-0.01em] text-foreground">
                More on the way
              </p>
              <p className="mt-2 text-sm leading-relaxed text-muted-foreground">
                New Orvale products will appear here as they ship.
              </p>
            </div>
          )}
        </div>
      </section>
    </>
  );
}