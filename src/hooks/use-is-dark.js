import { useEffect, useState } from "react";

export default function useIsDark() {
  const [dark, setDark] = useState(false);

  useEffect(() => {
    const root = document.documentElement;
    const read = () =>
      setDark(
        root.classList.contains("dark") || root.getAttribute("data-theme") === "dark",
      );

    read();
    const observer = new MutationObserver(read);
    observer.observe(root, { attributes: true, attributeFilter: ["class", "data-theme"] });
    return () => observer.disconnect();
  }, []);

  return dark;
}