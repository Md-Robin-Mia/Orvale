const STEPS = [
  {
    step: "01",
    title: "Download the APK",
    body: "Choose the build that matches your phone from the download center.",
  },
  {
    step: "02",
    title: "Allow the install",
    body: "Android will ask once. Allow installs from your browser or file manager.",
  },
  {
    step: "03",
    title: "Pick a channel",
    body: "Open the app, choose a channel, and press play. That's the whole setup.",
  },
];

export default function InstallSteps() {
  return (
    <section className="border-y border-border bg-card/60">
      <div className="mx-auto max-w-6xl px-5 py-16 md:py-20">
        <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent-ink">Install</p>
        <h2 className="mt-3 font-heading text-3xl font-extrabold leading-[1.05] tracking-[-0.03em] text-foreground sm:text-4xl">
          Three steps to connected
        </h2>

        <div className="mt-10 grid gap-8 sm:grid-cols-3 sm:gap-6">
          {STEPS.map((item) => (
            <div key={item.step} className="border-t-2 border-foreground pt-4">
              <p className="font-mono text-xs font-bold tracking-[0.14em] text-accent-ink">
                {item.step}
              </p>
              <h3 className="mt-2 font-heading text-lg font-bold tracking-[-0.01em] text-foreground">
                {item.title}
              </h3>
              <p className="mt-2 text-sm leading-relaxed text-muted-foreground">{item.body}</p>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
}