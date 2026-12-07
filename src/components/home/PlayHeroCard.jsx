const EQ_HEIGHTS = [7, 15, 10, 19];
const EQ_DELAYS = [0.1, 0.35, 0.2, 0.55];

function Equalizer({ side }) {
  return (
    <div
      className={`orvale-eq absolute top-1/2 flex h-[25px] -translate-y-1/2 items-center gap-[3px] ${
        side === "left" ? "left-0" : "right-0"
      }`}
    >
      {EQ_HEIGHTS.map((height, index) => (
        <b
          key={index}
          className="block w-[2px] rounded-[3px] bg-[#a3e635] shadow-[0_0_7px_#a3e63566]"
          style={{ height: `${height}px`, animationDelay: `${EQ_DELAYS[index]}s` }}
        />
      ))}
    </div>
  );
}

export default function PlayHeroCard() {
  return (
    <section
      aria-label="Orvale Play"
      className="relative mx-auto flex aspect-square w-full max-w-[440px] flex-col justify-center overflow-hidden rounded-[19px] orvale-panel px-5 text-foreground"
    >
      <style>{`
        @keyframes orvale-wave { to { transform: scaleY(.55); opacity: .65 } }
        @keyframes orvale-prism { 0%, 100% { transform: rotate(0deg) } 50% { transform: rotate(4deg) } }
        @keyframes orvale-aura { 0%, 100% { opacity: .48; transform: scale(.9) } 50% { opacity: .8; transform: scale(1.08) } }
        .orvale-prism { animation: orvale-prism 12s ease-in-out infinite }
        .orvale-aura { background: radial-gradient(circle, #4383ff2b 0%, #a3e63516 42%, transparent 72%); filter: blur(8px); animation: orvale-aura 4s ease-in-out infinite }
        .orvale-eq b { animation: orvale-wave 1.2s ease-in-out infinite alternate }
        .orvale-panel { background: hsl(var(--background)) }
        @media (prefers-reduced-motion: reduce) {
          .orvale-prism, .orvale-aura, .orvale-eq b { animation: none }
        }
      `}</style>

      <div className="relative z-[1] flex flex-col items-center gap-5">
        <div className="relative grid h-[148px] w-[166px] place-items-center">
          <span className="orvale-aura absolute h-44 w-44 rounded-full" aria-hidden="true" />
          <svg className="orvale-prism absolute h-[124px] w-[124px]" viewBox="0 0 100 100" aria-hidden="true">
            <path d="M50 3 90 26v48L50 97 10 74V26z" fill="none" stroke="#4383ff" strokeWidth="1.2" opacity="0.75" />
            <path className="orvale-prism-inner" d="m50 12 32 18v40L50 88 18 70V30z" fill="none" stroke="#a3e635" strokeWidth="1.2" opacity="0.58" />
            <path className="orvale-prism-facet" d="M10 26 50 50l40-24M50 50v47M18 70l32-20 32 20" fill="none" stroke="#8cb4ff" strokeWidth="1.2" opacity="0.42" />
          </svg>

          <Equalizer side="left" />

          <img
            src="/orvale-play-icon.png"
            alt=""
            className="relative h-[88px] w-[124px] object-contain drop-shadow-[0_0_24px_#a3e63530]"
          />

          <Equalizer side="right" />
        </div>

        <div className="flex items-center gap-3 rounded-full border border-[#60718b66] bg-[linear-gradient(180deg,#18283f,#101a2b)] px-5 py-3 text-sm font-[650] text-[#e2e8f0] shadow-[inset_0_1px_#ffffff0b,0_5px_16px_#0003]">
          <i className="block h-2 w-2 rounded-full bg-[#a3e635] shadow-[0_0_10px_#a3e6aa]" />
          Now playing
        </div>
      </div>
    </section>
  );
}