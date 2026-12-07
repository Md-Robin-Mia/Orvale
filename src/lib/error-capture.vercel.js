import { createMiddleware } from "@tanstack/react-start";

// Base44 telemetry requires Cloudflare request headers; Vercel logs server failures itself.
export const errorCaptureFunctionMiddleware = createMiddleware({ type: "function" }).server(({ next }) =>
  next(),
);

export const errorCaptureRequestMiddleware = createMiddleware({ type: "request" }).server(({ next }) =>
  next(),
);

export const recordFunctionError = () => {};
export const recordRequestError = () => {};
export const recordErrorResponse = () => {};
export const recordRouteError = () => {};
