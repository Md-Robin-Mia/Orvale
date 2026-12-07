import { cn } from "@/lib/utils";

export const ORVALE_MARK_URL =
  "https://base44.app/api/apps/6b16ebe29b733ac06e0c2015/files/mp/public/6b16ebe29b733ac06e0c2015/accc98589200ec9aa96e9db3b16e0fd3_orvale-mark.png";

export default function OrvaleMark({ className, alt = "Orvale" }) {
  return (
    <span
      className={cn(
        "relative inline-grid aspect-square shrink-0 place-items-center overflow-hidden rounded-[26%] border border-white/10 bg-[#121212] shadow-[0_18px_40px_-20px_rgba(0,0,0,0.8)]",
        className,
      )}
    >
      <img src={ORVALE_MARK_URL} alt={alt} className="h-[58%] w-[58%] object-contain" />
    </span>
  );
}