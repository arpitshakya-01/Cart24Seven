import { describe, expect, it } from "vitest";
import { calculateDeliveryCharge } from "./deliveryCharge.js";

describe("calculateDeliveryCharge", () => {
  it("charges below ₹499 and waives the charge at and above the threshold", () => {
    expect(calculateDeliveryCharge(0)).toBe(40);
    expect(calculateDeliveryCharge(498.99)).toBe(40);
    expect(calculateDeliveryCharge(499)).toBe(0);
    expect(calculateDeliveryCharge(500)).toBe(0);
  });
  it("rejects negative and non-numeric order totals", () => {
    expect(() => calculateDeliveryCharge(-1)).toThrow(RangeError);
    expect(() => calculateDeliveryCharge("not a total")).toThrow(RangeError);
  });
});
