import { useEffect, useState } from "react";
import { Check, Copy, Download } from "lucide-react";
import { ARCH_LABELS } from "@/components/home/ReleasePanel";

export default function ReleaseRow({ release }) {
  const [copied, setCopied] = useState(false);
  const checksum = release.sha256 || "";

  useEffect(() => {
    if (!copied) return;
    const timer = setTimeout(() => setCopied(false), 1600);
    return () => clearTimeout(timer);
  }, [copied]);

  const copy = () => {
    if (!checksum) return;
    navigator.clipboard.writeText(checksum).then(() => setCopied(true)).catch(() => {});
  };

  return (
    <div className="px-5 py-5 md:px-6">
      <div className="flex flex-wrap items-start justify-between gap-4">
        <div>
          <div className="flex items-center gap-2">
            <p className="font-heading text-lg font-bold tracking-[-0.01em] text-foreground">
              {ARCH_LABELS[release.arch] ?? release.arch}
            </p>
            <span className="rounded-full bg-secondary px-2 py-0.5 text-[11px] font-bold text-foreground">
              {release.version_label || `v${release.version}`}
            </span>
          </div>
          <p className="mt-1 text-xs text-muted-foreground">
            {release.file_size || "Size pending"}
            {release.release_date ? ` · Released ${release.release_date}` : ""}
          </p>
        </div>

        {release.download_url ? (
          <a
            href={release.download_url}
            download={release.file_name || `orvale-play-${release.version}-${release.arch}.apk`}
            rel="noreferrer"
            className="inline-flex items-center gap-2 rounded-lg bg-accent px-5 py-2.5 text-sm font-bold text-accent-foreground transition hover:brightness-95"
          >
            <Download className="h-4 w-4" />
            Download APK
          </a>
        ) : (
          <span className="inline-flex cursor-not-allowed items-center gap-2 rounded-lg border border-border px-5 py-2.5 text-sm font-bold text-muted-foreground">
            <Download className="h-4 w-4" />
            Link coming soon
          </span>
        )}
      </div>

      <div className="mt-4 flex items-center gap-3 rounded-lg bg-secondary/70 px-3 py-2">
        <span className="shrink-0 text-[10px] font-bold uppercase tracking-[0.14em] text-muted-foreground">
          SHA-256
        </span>
        <code className="truncate font-mono text-[11px] text-foreground/80">
          {checksum || "Published with the file"}
        </code>
        {checksum && (
          <button
            type="button"
            onClick={copy}
            aria-label="Copy checksum"
            className="ml-auto grid h-7 w-7 shrink-0 place-items-center rounded-md text-muted-foreground transition hover:bg-card hover:text-foreground"
          >
            {copied ? <Check className="h-3.5 w-3.5" /> : <Copy className="h-3.5 w-3.5" />}
          </button>
        )}
      </div>
    </div>
  );
}