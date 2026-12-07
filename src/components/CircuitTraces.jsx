import { cn } from "@/lib/utils";

export default function CircuitTraces({ className }) {
  return (
    <svg
      aria-hidden="true"
      viewBox="0 0 420 420"
      preserveAspectRatio="xMidYMid slice"
      fill="none"
      className={cn("pointer-events-none absolute inset-0 h-full w-full", className)}
    >
      <g className="stroke-accent" strokeWidth="2" strokeLinecap="round" opacity="0.6">
        <path d="M-30 300 H70 a24 24 0 0 0 24-24 V120 a24 24 0 0 1 24-24 H250" />
      </g>
      <g className="stroke-accent" strokeWidth="1.2" strokeLinecap="round" opacity="0.3">
        <path d="M-30 340 H40" />
        <path d="M300 420 V350 a18 18 0 0 1 18-18 H430" />
      </g>
      <g className="stroke-white" strokeWidth="1.2" strokeLinecap="round" opacity="0.1">
        <path d="M-30 322 H60 a40 40 0 0 0 40-40 V140 a40 40 0 0 1 40-40 H262" />
        <path d="M-30 360 H30" />
      </g>
      <g className="fill-accent">
        <circle cx="250" cy="96" r="4.5" />
        <circle cx="318" cy="332" r="3.5" opacity="0.6" />
      </g>
    </svg>
  );
}