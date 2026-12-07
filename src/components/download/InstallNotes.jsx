const COMPAT = [
  "Android 8.0 (Oreo) or newer",
  "ARM64 phones and tablets",
  "ARM32 builds for older devices",
  "No sign-up needed to watch",
];

const STEPS = [
  "Download the build that matches your phone.",
  "Allow installs from your browser or file manager when Android asks.",
  "Open the app, choose a channel, and press play.",
];

export default function InstallNotes() {
  return (
    <div className="grid gap-10 md:grid-cols-2 md:gap-14">
      <div>
        <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent-ink">
          Compatibility
        </p>
        <ul className="mt-4 space-y-2.5">
          {COMPAT.map((item) => (
            <li key={item} className="flex gap-3 text-sm text-foreground/80">
              <span className="mt-1.5 h-1.5 w-1.5 shrink-0 rounded-full bg-accent" />
              {item}
            </li>
          ))}
        </ul>
      </div>

      <div>
        <p className="text-[11px] font-bold uppercase tracking-[0.2em] text-accent-ink">
          Before you install
        </p>
        <ol className="mt-4 space-y-3">
          {STEPS.map((item, index) => (
            <li key={item} className="flex gap-3 text-sm text-foreground/80">
              <span className="font-mono text-xs font-bold text-muted-foreground">
                0{index + 1}
              </span>
              {item}
            </li>
          ))}
        </ol>
      </div>
    </div>
  );
}