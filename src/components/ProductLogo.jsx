import { cn } from "@/lib/utils";
import OrvaleMark from "@/components/OrvaleMark";

const SIZES = {
  sm: { mark: "h-7 w-7", text: "text-[15px]" },
  md: { mark: "h-9 w-9 md:h-11 md:w-11", text: "text-lg md:text-xl" },
  lg: { mark: "h-11 w-11 md:h-14 md:w-14", text: "text-2xl md:text-3xl" },
};

export default function ProductLogo({ size = "md", name = "Orvale Play", onDark = false, className }) {
  const style = SIZES[size] ?? SIZES.md;

  return (
    <span className={cn("inline-flex items-center gap-2.5 md:gap-3", className)}>
      <OrvaleMark className={style.mark} alt="" />
      <span
        className={cn(
          "font-heading font-extrabold leading-none tracking-[-0.03em]",
          style.text,
          onDark ? "text-ink-foreground" : "text-foreground",
        )}
      >
        {name}
      </span>
    </span>
  );
}