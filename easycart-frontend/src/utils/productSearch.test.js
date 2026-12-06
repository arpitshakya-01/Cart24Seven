import { describe, expect, it } from "vitest";
import { productCategory, searchProducts } from "./productSearch.js";

const products = [
  { id: 1, name: "Wireless Headphones", brand: "Acme", category: { categoryName: "Electronics" } },
  { id: 2, productName: "Running Shoes", brand: "Acme", category: "Footwear" },
  { id: 3, name: "Desk Lamp", brand: "Bright", category: null },
];

describe("product search", () => {
  it("matches by name, category, and brand without case sensitivity", () => {
    expect(searchProducts(products, "ACME electronics")).toEqual([products[0]]);
    expect(searchProducts(products, "running acme")).toEqual([products[1]]);
    expect(searchProducts(products, "FOOTWEAR")).toEqual([products[1]]);
  });
  it("returns no results for blank or unmatched queries", () => {
    expect(searchProducts(products, "   ")).toEqual([]);
    expect(searchProducts(products, "camera")).toEqual([]);
    expect(productCategory(products[0])).toBe("Electronics");
    expect(productCategory(products[2])).toBe("");
  });
});
