const VALUES = [
  {
    title: "Small by design",
    body: "Each product does one job and does it without a learning curve.",
  },
  {
    title: "No dark patterns",
    body: "No forced accounts, no hidden switches, no settings that fight you.",
  },
  {
    title: "Built in-house",
    body: "Design, engineering and releases are handled by Orvale, end to end.",
  },
];

export default function ValuesRow() {
  return (
    <section className="border-t border-border bg-card/60">
      <div className="mx-auto max-w-6xl px-5 py-16 md:py-20">
        <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent-ink">
          Why Orvale
        </p>
        <h2 className="mt-3 font-heading text-3xl font-extrabold leading-[1.05] tracking-[-0.03em] text-foreground sm:text-4xl">
          A company you can install
        </h2>

        <div className="mt-10 grid gap-8 sm:grid-cols-3 sm:gap-6">
          {VALUES.map((value) => (
            <div key={value.title} className="border-t-2 border-foreground pt-4">
              <h3 className="font-heading text-lg font-bold tracking-[-0.01em] text-foreground">
                {value.title}
              </h3>
              <p className="mt-2 text-sm leading-relaxed text-muted-foreground">{value.body}</p>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
}