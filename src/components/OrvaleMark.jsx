import { cn } from "@/lib/utils";

export const ORVALE_MARK_URL =
  "/orvale-play-icon.png";

export default function OrvaleMark({ className, alt = "Orvale" }) {
  return (
    <span
      className={cn(
        "relative inline-grid aspect-square shrink-0 place-items-center overflow-hidden rounded-[26%] border border-border/60 bg-white shadow-[0_18px_40px_-20px_rgba(0,0,0,0.3)]",
        className,
      )}
    >
      <img src={ORVALE_MARK_URL} alt={alt} className="h-full w-full object-contain" />
    </span>
  );
}