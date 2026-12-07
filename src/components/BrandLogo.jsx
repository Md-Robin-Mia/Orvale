import { cn } from "@/lib/utils";
import useIsDark from "@/hooks/use-is-dark";

export const BRAND_MARK_URL =
  "https://base44.app/api/apps/6b16ebe29b733ac06e0c2015/files/mp/public/6b16ebe29b733ac06e0c2015/b9919c012dd379c68487ee8b7cc7f6e5_orvale-mark-clean.png";

export const BRAND_WORD_URL =
  "https://base44.app/api/apps/6b16ebe29b733ac06e0c2015/files/mp/public/6b16ebe29b733ac06e0c2015/ffa8d0e04f2ac2cdb641795eec9ae2f8_orvale-wordmark-clean.png";

const MARK_LIGHT_BG =
  "https://base44.app/api/apps/6b16ebe29b733ac06e0c2015/files/mp/public/6b16ebe29b733ac06e0c2015/e1be418461e21ed4060cba960d3681d9_orvale-mark-light.png";

const WORD_LIGHT_BG =
  "https://base44.app/api/apps/6b16ebe29b733ac06e0c2015/files/mp/public/6b16ebe29b733ac06e0c2015/84e60c3d1105789e511944d7276840ab_orvale-word-light.png";

export default function BrandLogo({ size = "sm", onDark = false }) {
  const isDark = useIsDark();
  const lg = size === "lg";
  const lightLogo = onDark || isDark;

  return (
    <span className={cn("inline-flex items-center", lg ? "gap-4" : "gap-2.5")}>
      <img
        src={lightLogo ? BRAND_MARK_URL : MARK_LIGHT_BG}
        alt=""
        className={lg ? "h-16 w-auto" : "h-7 w-auto"}
      />
      <img
        src={lightLogo ? BRAND_WORD_URL : WORD_LIGHT_BG}
        alt="Orvale"
        className={lg ? "h-9 w-auto" : "h-[18px] w-auto"}
      />
    </span>
  );
}