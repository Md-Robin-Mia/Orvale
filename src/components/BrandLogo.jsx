import { cn } from "@/lib/utils";
import useIsDark from "@/hooks/use-is-dark";

export const BRAND_MARK_URL =
  "/orvale-play-icon.png";

export default function BrandLogo({ size = "sm", onDark = false }) {
  const isDark = useIsDark();
  const lg = size === "lg";
  const lightText = onDark || isDark;

  return (
    <span className={cn("inline-flex items-center", lg ? "gap-4" : "gap-2.5")}>
      <span className={cn("overflow-hidden rounded-lg bg-white", lg ? "h-16 w-16" : "h-7 w-7")}>
        <img src={BRAND_MARK_URL} alt="" className="h-full w-full object-contain" />
      </span>
      <span
        className={cn(
          "font-heading font-extrabold tracking-[-0.04em]",
          lg ? "text-3xl" : "text-[15px]",
          lightText ? "text-ink-foreground" : "text-foreground",
        )}
      >
        Orvale
      </span>
    </span>
  );
}