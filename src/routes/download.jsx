import { createFileRoute } from "@tanstack/react-router";
import { listReleases } from "@/lib/server-fns";
import ReleaseRow from "@/components/download/ReleaseRow";
import InstallNotes from "@/components/download/InstallNotes";

export const Route = createFileRoute("/download")({
  head: () => ({
    meta: [
      { title: "Download Orvale Play for Android | Orvale" },
      {
        name: "description",
        content:
          "Download the Orvale Play APK for Android. Compare build variants, check compatibility, and verify the SHA-256 checksum.",
      },
    ],
  }),
  loader: () => listReleases(),
  component: DownloadPage,
});

function DownloadPage() {
  const releases = Route.useLoaderData();
  const current = releases[0];

  return (
    <>
      <section className="mx-auto max-w-6xl px-5 pb-10 pt-14 md:pt-20">
        <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent-ink">
          Android APK
        </p>
        <h1 className="mt-3 max-w-2xl font-heading text-4xl font-extrabold leading-[0.98] tracking-[-0.035em] text-foreground sm:text-5xl md:text-6xl">
          Download center
        </h1>
        <p className="mt-5 max-w-xl text-base leading-relaxed text-muted-foreground">
          {current
            ? `Current build ${current.version_label || `v${current.version}`}. ${
                releases.length > 1 ? "Choose the variant for your device and " : ""
              }Check the checksum before you install.`
            : "Builds will be listed here as soon as they are published."}
        </p>
      </section>

      <section className="mx-auto max-w-6xl px-5 pb-16">
        <div className="divide-y divide-border overflow-hidden rounded-2xl border border-border bg-card">
          {releases.map((release) => (
            <ReleaseRow key={release.id} release={release} />
          ))}
          {releases.length === 0 && (
            <p className="px-6 py-10 text-sm text-muted-foreground">
              No APK builds have been published yet.
            </p>
          )}
        </div>
        <p className="mt-4 text-xs text-muted-foreground">
          Install only files you downloaded from this page, and compare the checksum if you got the
          APK from somewhere else.
        </p>
      </section>

      <section className="border-t border-border bg-card/60">
        <div className="mx-auto max-w-6xl px-5 py-14 md:py-20">
          <InstallNotes />
        </div>
      </section>
    </>
  );
}