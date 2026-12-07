import { Link } from "@tanstack/react-router";
import { ArrowRight, Download } from "lucide-react";
import PlayHeroCard from "@/components/home/PlayHeroCard";

export default function CompanyHero() {
  return (
    <section className="mx-auto max-w-6xl px-5 pb-16 pt-12 md:pb-24 md:pt-20">
      <div className="grid items-center gap-10 md:grid-cols-[1.05fr_0.95fr] md:gap-14">
        <div>
          <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent-ink">
            Orvale · Apps for Android
          </p>
          <h1 className="mt-4 font-heading text-[2.9rem] font-extrabold leading-[0.95] tracking-[-0.04em] text-foreground sm:text-6xl md:text-[4.25rem]">
            Small apps. Sharp focus
          </h1>
          <p className="mt-6 max-w-md text-base leading-relaxed text-muted-foreground md:text-lg">
            Orvale builds focused Android apps that do one job well. Orvale Play, our live TV app,
            is streaming today. More products are on the way.
          </p>

          <div className="mt-8 flex flex-wrap items-center gap-3">
            <Link
              to="/products"
              className="inline-flex items-center gap-2 rounded-lg bg-accent px-6 py-3.5 text-sm font-bold text-accent-foreground transition hover:brightness-95"
            >
              Explore products
              <ArrowRight className="h-4 w-4" />
            </Link>
            <Link
              to="/download"
              className="inline-flex items-center gap-2 rounded-lg border border-border bg-card px-6 py-3.5 text-sm font-bold text-foreground transition hover:border-foreground/25"
            >
              <Download className="h-4 w-4" />
              Get Orvale Play
            </Link>
          </div>

          <p className="mt-6 text-sm text-muted-foreground">Orvale Play · Android 8.0+</p>
        </div>

        <PlayHeroCard />
      </div>
    </section>
  );
}