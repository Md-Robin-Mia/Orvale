import { Briefcase, GraduationCap, Trophy, User } from "lucide-react";

const AUDIENCES = [
  {
    icon: User,
    title: "Everyday viewers",
    body: "Open the app, tap a channel, start watching. No sign-up, no setup.",
  },
  {
    icon: Trophy,
    title: "Sports fans",
    body: "Keep live sports and match-day news one tap away from your home screen.",
  },
  {
    icon: GraduationCap,
    title: "Students",
    body: "Catch news and entertainment on campus or hostel Wi-Fi without a subscription.",
  },
  {
    icon: Briefcase,
    title: "Business travellers",
    body: "Watch local news and business channels from wherever you happen to be.",
  },
];

export default function AudienceStrip() {
  return (
    <section className="mx-auto max-w-6xl px-5 py-16 md:py-20">
      <div className="flex flex-wrap items-end justify-between gap-4">
        <div>
          <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent-ink">
            Who it's for
          </p>
          <h2 className="mt-3 font-heading text-3xl font-extrabold leading-[1.05] tracking-[-0.03em] text-foreground sm:text-4xl">
            Made for the way you watch
          </h2>
        </div>
        <p className="max-w-xs text-sm leading-relaxed text-muted-foreground">
          One small app, four kinds of evening. Switch channels whenever your mood changes.
        </p>
      </div>

      <div className="mt-10 grid gap-6 sm:grid-cols-2 lg:grid-cols-4">
        {AUDIENCES.map((item) => {
          const Icon = item.icon;
          return (
            <div key={item.title} className="border-t border-border pt-4">
              <Icon className="h-5 w-5 text-accent-ink" />
              <h3 className="mt-3 font-heading text-base font-bold tracking-[-0.01em] text-foreground">
                {item.title}
              </h3>
              <p className="mt-1.5 text-sm leading-relaxed text-muted-foreground">{item.body}</p>
            </div>
          );
        })}
      </div>
    </section>
  );
}