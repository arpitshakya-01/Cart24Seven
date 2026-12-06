import { describe, expect, it } from "vitest";
import { calculatePricing } from "./pricing.js";

describe("calculatePricing", () => {
  it("uses default fee and margin and applies GST, discount, and charm pricing", () => {
    const result = calculatePricing({ costPrice: 100, operatingCost: 10, discount: 10, gstRate: 18 });
    expect(result.error).toBeUndefined();
    expect(result.feePercent).toBe(8);
    expect(result.marginPercent).toBe(20);
    expect(result.taxablePrice).toBe(152.99);
    expect(result.price).toBe(180.53);
    expect(result.mrp).toBe(200.59);
  });
  it("respects custom fee, margin, and tax rates", () => {
    const result = calculatePricing({ costPrice: 100, platformFeePercent: 10, profitMarginPercent: 30, gstRate: 5 });
    expect(result.taxablePrice).toBe(166.99);
    expect(result.price).toBe(175.34);
  });
  it("rejects missing cost and unsupported tax rates", () => {
    expect(calculatePricing({ costPrice: " " }).error).toMatch(/Enter product cost/);
    expect(calculatePricing({ costPrice: 100, gstRate: 7 }).error).toMatch(/HSN code/);
  });
});
