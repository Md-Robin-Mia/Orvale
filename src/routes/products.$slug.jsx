import { createFileRoute, Link, notFound } from "@tanstack/react-router";
import { ArrowLeft, ArrowUpRight } from "lucide-react";
import ProductLogo from "@/components/ProductLogo";
import { getProductBySlug } from "@/lib/server-fns";

const STATUS = {
  live: { label: "Live", className: "bg-accent text-accent-foreground" },
  beta: { label: "Beta", className: "bg-secondary text-foreground" },
  coming_soon: { label: "Coming soon", className: "border border-border text-muted-foreground" },
};

export const Route = createFileRoute("/products/$slug")({
  loader: async ({ params }) => {
    const product = await getProductBySlug({ data: { slug: params.slug } });
    if (!product) throw notFound();
    return product;
  },
  head: ({ loaderData }) => ({
    meta: [
      { title: `${loaderData?.name ?? "Product"} | Orvale` },
      { name: "description", content: loaderData?.tagline ?? "" },
    ],
  }),
  component: ProductPage,
});

function lines(value) {
  return (value || "")
    .split("\n")
    .map((line) => line.trim())
    .filter(Boolean);
}

function ProductPage() {
  const product = Route.useLoaderData();
  const status = STATUS[product.status] ?? STATUS.live;
  const paragraphs = lines(product.description);
  const highlights = lines(product.highlights);
  const link = product.link || "";
  const isInternal = link.startsWith("/");
  const buttonLabel = product.status === "live" ? `Get ${product.name}` : "Learn more";

  return (
    <>
      <section className="mx-auto max-w-6xl px-5 pt-10 md:pt-14">
        <Link
          to="/products"
          className="inline-flex items-center gap-1.5 text-[11px] font-bold uppercase tracking-[0.14em] text-muted-foreground transition hover:text-foreground"
        >
          <ArrowLeft className="h-3.5 w-3.5" />
          All products
        </Link>
      </section>

      <section className="mx-auto max-w-6xl px-5 pb-20 pt-6 md:pb-24">
        <div className="grid gap-10 md:grid-cols-[1.3fr_0.7fr] md:gap-16">
          <div>
            <span
              className={`inline-block rounded-full px-2.5 py-1 text-[10px] font-bold uppercase tracking-[0.1em] ${status.className}`}
            >
              {status.label}
            </span>
            <h1 className="mt-4">
              <ProductLogo size="lg" name={product.name} />
            </h1>
            <p className="mt-5 max-w-xl text-base leading-relaxed text-muted-foreground md:text-lg">
              {product.tagline}
            </p>

            {paragraphs.length > 0 && (
              <div className="mt-8 space-y-4">
                {paragraphs.map((paragraph) => (
                  <p key={paragraph} className="max-w-xl text-sm leading-relaxed text-foreground/80">
                    {paragraph}
                  </p>
                ))}
              </div>
            )}

            {highlights.length > 0 && (
              <ul className="mt-8 space-y-2">
                {highlights.map((highlight) => (
                  <li
                    key={highlight}
                    className="flex gap-3 text-sm leading-relaxed text-foreground/80"
                  >
                    <span className="mt-1.5 h-1.5 w-1.5 shrink-0 rounded-full bg-accent" />
                    {highlight}
                  </li>
                ))}
              </ul>
            )}
          </div>

          <aside className="h-fit rounded-2xl border border-border bg-card p-6">
            <dl className="space-y-4">
              <div className="flex items-center justify-between gap-4 border-b border-border pb-3">
                <dt className="text-[10px] font-bold uppercase tracking-[0.14em] text-muted-foreground">
                  Status
                </dt>
                <dd className="text-sm font-semibold text-foreground">{status.label}</dd>
              </div>
              <div className="flex items-center justify-between gap-4 border-b border-border pb-3">
                <dt className="text-[10px] font-bold uppercase tracking-[0.14em] text-muted-foreground">
                  Platform
                </dt>
                <dd className="text-sm font-semibold text-foreground">
                  {product.platform || "Android"}
                </dd>
              </div>
              <div className="flex items-center justify-between gap-4">
                <dt className="text-[10px] font-bold uppercase tracking-[0.14em] text-muted-foreground">
                  Company
                </dt>
                <dd className="text-sm font-semibold text-foreground">Orvale</dd>
              </div>
            </dl>

            <div className="mt-6">
              {isInternal && (
                <Link
                  to={link}
                  className="inline-flex w-full items-center justify-center gap-2 rounded-lg bg-accent px-5 py-3 text-sm font-bold text-accent-foreground transition hover:brightness-95"
                >
                  {buttonLabel}
                  <ArrowUpRight className="h-4 w-4" />
                </Link>
              )}
              {link && !isInternal && (
                <a
                  href={link}
                  target="_blank"
                  rel="noreferrer"
                  className="inline-flex w-full items-center justify-center gap-2 rounded-lg bg-accent px-5 py-3 text-sm font-bold text-accent-foreground transition hover:brightness-95"
                >
                  {buttonLabel}
                  <ArrowUpRight className="h-4 w-4" />
                </a>
              )}
              {!link && (
                <p className="rounded-lg bg-secondary px-4 py-3 text-center text-[10px] font-bold uppercase tracking-[0.12em] text-muted-foreground">
                  Coming soon
                </p>
              )}
            </div>
          </aside>
        </div>
      </section>
    </>
  );
}