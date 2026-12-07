import { PlayCircle, ShieldCheck, Star, Tv } from "lucide-react";

const FEATURES = [
  {
    icon: Tv,
    title: "Channels by category",
    body: "Browse news, sports, movies and music in the in-app catalogue. Channels appear as they go live.",
  },
  {
    icon: PlayCircle,
    title: "A player that stays out of the way",
    body: "Full-screen playback with picture-in-picture, so you can keep watching while you use your phone.",
  },
  {
    icon: Star,
    title: "Favourites and recents",
    body: "Pin the channels you watch daily and jump straight back into the last one you opened.",
  },
  {
    icon: ShieldCheck,
    title: "Know what you install",
    body: "Every APK lists its size and SHA-256 checksum, so you can verify the file before it touches your phone.",
  },
];

export default function FeatureGrid() {
  return (
    <section id="features" className="border-t border-border bg-card/60">
      <div className="mx-auto max-w-6xl px-5 py-16 md:py-24">
        <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent-ink">Features</p>
        <h2 className="mt-3 max-w-2xl font-heading text-3xl font-extrabold leading-[1.05] tracking-[-0.03em] text-foreground sm:text-4xl md:text-5xl">
          Pick a channel. Press play. Done
        </h2>

        <div className="mt-12 grid overflow-hidden rounded-2xl sm:grid-cols-2">
          {FEATURES.map((feature) => {
            const Icon = feature.icon;
            return (
              <div key={feature.title} className="bg-card p-7 transition hover:bg-secondary/60 md:p-9">
                <span className="grid h-10 w-10 place-items-center rounded-lg bg-accent text-accent-foreground">
                  <Icon className="h-[18px] w-[18px]" />
                </span>
                <h3 className="mt-5 font-heading text-lg font-bold tracking-[-0.01em] text-foreground">
                  {feature.title}
                </h3>
                <p className="mt-2 text-sm leading-relaxed text-muted-foreground">{feature.body}</p>
              </div>
            );
          })}
        </div>
      </div>
    </section>
  );
}