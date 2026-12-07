import { Link } from "@tanstack/react-router";
import { ArrowUpRight } from "lucide-react";
import ProductLogo from "@/components/ProductLogo";

const STATUS = {
  live: { label: "Live", className: "bg-accent text-accent-foreground" },
  beta: { label: "Beta", className: "bg-secondary text-foreground" },
  coming_soon: { label: "Coming soon", className: "border border-border text-muted-foreground" },
};

export default function ProductCard({ product }) {
  const status = STATUS[product.status] ?? STATUS.live;

  return (
    <Link
      to="/products/$slug"
      params={{ slug: product.slug }}
      className="group flex flex-col justify-between rounded-2xl border border-border bg-card p-7 transition hover:border-foreground/25"
    >
      <div>
        <div className="flex items-start justify-between gap-3">
          <ProductLogo size="sm" name={product.name} />
          <span
            className={`shrink-0 rounded-full px-2.5 py-1 text-[10px] font-bold uppercase tracking-[0.1em] ${status.className}`}
          >
            {status.label}
          </span>
        </div>
        <p className="mt-3 text-sm leading-relaxed text-muted-foreground">{product.tagline}</p>
      </div>

      <div className="mt-8 flex items-center justify-between text-[10px] font-bold uppercase tracking-[0.14em] text-muted-foreground">
        <span>{product.platform || "Android"}</span>
        <ArrowUpRight className="h-4 w-4 transition group-hover:text-foreground" />
      </div>
    </Link>
  );
}