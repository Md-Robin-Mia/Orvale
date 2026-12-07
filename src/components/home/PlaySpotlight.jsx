import { Link } from "@tanstack/react-router";
import { Download } from "lucide-react";
import ProductLogo from "@/components/ProductLogo";
import CircuitTraces from "@/components/CircuitTraces";

export default function PlaySpotlight({ version }) {
  return (
    <section className="mx-auto max-w-6xl px-5 py-16 md:py-20">
      <div className="relative overflow-hidden rounded-3xl bg-ink px-7 py-12 text-ink-foreground md:px-12 md:py-14">
        <CircuitTraces />

        <div className="relative grid gap-8 md:grid-cols-[1.2fr_0.8fr] md:items-end">
          <div>
            <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent">
              Featured product
            </p>
            <h2 className="mt-3">
              <ProductLogo size="md" onDark />
            </h2>
            <p className="mt-4 max-w-lg text-sm leading-relaxed text-ink-foreground/60 md:text-base">
              Live TV for Android. Open the app, pick a channel, and press play. No sign-up, no
              subscription, no clutter.
            </p>
          </div>

          <div className="flex flex-col gap-4 md:items-end">
            <div className="flex flex-wrap gap-2 text-[10px] font-bold uppercase tracking-[0.12em] text-ink-foreground/50">
              <span className="rounded-full border border-ink-foreground/15 px-3 py-1">
                No sign-up
              </span>
              <span className="rounded-full border border-ink-foreground/15 px-3 py-1">One tap</span>
              {version && (
                <span className="rounded-full border border-ink-foreground/15 px-3 py-1">
                    {version}
                </span>
              )}
            </div>
            <Link
              to="/download"
              className="inline-flex items-center gap-2 rounded-lg bg-accent px-6 py-3.5 text-sm font-bold text-accent-foreground transition hover:brightness-95"
            >
              <Download className="h-4 w-4" />
              Download for Android
            </Link>
          </div>
        </div>
      </div>
    </section>
  );
}