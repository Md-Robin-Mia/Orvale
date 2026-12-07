import ProductCard from "@/components/products/ProductCard";

export default function ProductGrid({ products }) {
  return (
    <section id="products" className="border-t border-border">
      <div className="mx-auto max-w-6xl px-5 py-16 md:py-24">
        <div className="flex flex-wrap items-end justify-between gap-4">
          <div>
            <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent-ink">
              Products
            </p>
            <h2 className="mt-3 font-heading text-3xl font-extrabold leading-[1.05] tracking-[-0.03em] text-foreground sm:text-4xl md:text-5xl">
              What Orvale builds
            </h2>
          </div>
          <p className="max-w-xs text-sm leading-relaxed text-muted-foreground">
            Every Orvale product does one job well. Open one to see what it does and where to get
            it.
          </p>
        </div>

        <div className="mt-12 grid gap-5 sm:grid-cols-2 lg:grid-cols-3">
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
      </div>
    </section>
  );
}