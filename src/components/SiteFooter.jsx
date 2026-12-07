import { Link } from "@tanstack/react-router";
import BrandLogo from "@/components/BrandLogo";

const LINKS = [
  { label: "Home", to: "/" },
  { label: "Products", to: "/products" },
  { label: "Download center", to: "/download" },
];

export default function SiteFooter() {
  return (
    <footer className="bg-ink text-ink-foreground">
      <div className="mx-auto max-w-6xl px-5 py-14">
        <div className="grid gap-10 md:grid-cols-[1.6fr_1fr_1fr]">
          <div>
            <BrandLogo onDark />
            <p className="mt-4 max-w-sm text-sm leading-relaxed text-ink-foreground/60">
              Orvale builds focused Android apps. Orvale Play, our live TV app, is streaming today
              and new products are on the way.
            </p>
          </div>

          <div>
            <p className="text-[11px] font-bold uppercase tracking-[0.18em] text-ink-foreground/40">
              Product
            </p>
            <ul className="mt-4 space-y-2.5">
              {LINKS.map((link) => (
                <li key={link.label}>
                  <Link
                    to={link.to}
                    hash={link.hash}
                    className="text-sm text-ink-foreground/70 transition hover:text-ink-foreground"
                  >
                    {link.label}
                  </Link>
                </li>
              ))}
            </ul>
          </div>

          <div>
            <p className="text-[11px] font-bold uppercase tracking-[0.18em] text-ink-foreground/40">
              Install
            </p>
            <ul className="mt-4 space-y-2.5 text-sm text-ink-foreground/70">
              <li>Android 8.0 or newer</li>
              <li>ARM64 and ARM32 builds</li>
              <li>SHA-256 checksum on every APK</li>
              <li>Light and dark themes</li>
            </ul>
          </div>
        </div>

        <div className="mt-12 flex flex-col gap-2 border-t border-ink-foreground/10 pt-6 text-xs text-ink-foreground/40 sm:flex-row sm:items-center sm:justify-between">
          <p>© 2026 Orvale. All rights reserved.</p>
          <p>Orvale Play is a product of Orvale.</p>
        </div>
      </div>
    </footer>
  );
}