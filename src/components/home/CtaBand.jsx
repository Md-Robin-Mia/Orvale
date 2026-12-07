import { Link } from "@tanstack/react-router";
import { Download } from "lucide-react";

export default function CtaBand() {
  return (
    <section className="mx-auto max-w-6xl px-5 py-16 md:py-24">
      <div className="relative overflow-hidden rounded-3xl bg-ink px-7 py-12 text-ink-foreground md:px-12 md:py-16">
        <div className="pointer-events-none absolute inset-0 bg-[radial-gradient(circle,hsl(var(--accent))_1px,transparent_1px)] opacity-15 [background-size:22px_22px]" />
        <div className="relative flex flex-col items-start gap-8 md:flex-row md:items-center md:justify-between">
          <div className="max-w-lg">
            <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent">
              Get the build
            </p>
            <h2 className="mt-3 font-heading text-3xl font-extrabold leading-[1.02] tracking-[-0.03em] sm:text-4xl md:text-5xl">
              Every channel you watch, one tap away
            </h2>
            <p className="mt-4 text-sm leading-relaxed text-ink-foreground/60 md:text-base">
              Free to download for Android 8.0 and newer. Check the checksum, install, and start
              watching.
            </p>
          </div>
          <Link
            to="/download"
            className="inline-flex shrink-0 items-center gap-2 rounded-lg bg-accent px-6 py-3.5 text-sm font-bold text-accent-foreground transition hover:brightness-95"
          >
            <Download className="h-4 w-4" />
            Download for Android
          </Link>
        </div>
      </div>
    </section>
  );
}