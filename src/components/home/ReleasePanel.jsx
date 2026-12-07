import { Link } from "@tanstack/react-router";

export const ARCH_LABELS = {
  arm64: "ARM64 (64-bit)",
  arm32: "ARM32 (32-bit)",
  universal: "Universal",
};

export default function ReleasePanel({ releases }) {
  return (
    <section className="mx-auto max-w-6xl px-5 py-16 md:py-24">
      <div className="max-w-2xl">
        <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent-ink">
          APK downloads
        </p>
        <h2 className="mt-3 font-heading text-3xl font-extrabold leading-[1.05] tracking-[-0.03em] text-foreground sm:text-4xl md:text-5xl">
          Know what you install
        </h2>
        <p className="mt-4 text-base leading-relaxed text-muted-foreground">
          Compare the build variants, confirm device compatibility, and verify the SHA-256 checksum
          before installing.
        </p>
      </div>

      <div className="mt-10 overflow-hidden rounded-2xl border border-border bg-card">
        <div className="hidden grid-cols-[1.5fr_0.7fr_0.7fr_auto] gap-4 border-b border-border px-6 py-3 text-[10px] font-bold uppercase tracking-[0.16em] text-muted-foreground md:grid">
          <span>Variant</span>
          <span>Version</span>
          <span>Size</span>
          <span className="text-right">File</span>
        </div>

        {releases.map((release) => (
          <div
            key={release.id ?? release.arch}
            className="grid grid-cols-2 items-center gap-3 border-b border-border px-6 py-4 last:border-0"
          >
            <div className="md:col-span-1">
              <p className="text-sm font-semibold text-foreground">
                {ARCH_LABELS[release.arch] ?? release.arch}
              </p>
              <p className="mt-0.5 text-xs text-muted-foreground md:hidden">
                {release.version_label || `v${release.version}`} · {release.file_size}
              </p>
            </div>
            <p className="hidden text-sm text-muted-foreground md:block">
              {release.version_label || `v${release.version}`}
            </p>
            <p className="hidden text-sm text-muted-foreground md:block">{release.file_size}</p>
            <Link
              to="/download"
              className="justify-self-end rounded-lg border border-border px-4 py-2 text-xs font-bold text-foreground transition hover:border-foreground/25"
            >
              Details
            </Link>
          </div>
        ))}
        {releases.length === 0 && (
          <p className="px-6 py-8 text-sm text-muted-foreground">
            Builds will be listed here once published.
          </p>
        )}
      </div>

      <div className="mt-5 flex flex-wrap items-center gap-x-3 gap-y-1 text-xs text-muted-foreground">
        <span>A SHA-256 checksum is published for every file.</span>
        <Link
          to="/download"
          className="font-semibold text-foreground underline decoration-accent decoration-2 underline-offset-4"
        >
          Visit the download center
        </Link>
      </div>
    </section>
  );
}