import { afterEach, describe, expect, it, vi } from "vitest";
import { cleanup, fireEvent, render, screen } from "@testing-library/react";
import { MemoryRouter, Route, Routes } from "react-router-dom";
import ProductCard from "./ProductCard";
import Pagination from "./Pagination";
import RatingStars from "./RatingStars";
import RequireRole from "../router/RequireRole";

const cartMocks = vi.hoisted(() => ({ addToCart: vi.fn() }));
const wishlistMocks = vi.hoisted(() => ({ toggleWishlist: vi.fn(), isInWishlist: vi.fn(() => false) }));
const toastMocks = vi.hoisted(() => ({ toast: vi.fn() }));
const authMocks = vi.hoisted(() => ({ value: { user: { email: "buyer@example.com" }, role: "BUYER", isLoggedIn: true } }));
vi.mock("../context/CartContext", () => ({ useCart: () => ({ addToCart: cartMocks.addToCart }) }));
vi.mock("../context/WishlistContext", () => ({ useWishlist: () => wishlistMocks }));
vi.mock("../context/ToastContext", () => ({ useToast: () => toastMocks.toast }));
vi.mock("../context/AuthContext", () => ({ useAuth: () => authMocks.value }));
vi.mock("./ProductMediaSlider", () => ({ default: ({ name }) => <div>{name} image</div> }));
afterEach(() => { cleanup(); vi.clearAllMocks(); });

describe("ProductCard", () => {
  it("shows name and price and invokes cart action", () => {
    render(<MemoryRouter><ProductCard product={{ id: 3, name: "Desk lamp", price: 49.99, stock: 4 }}/></MemoryRouter>);
    expect(screen.getByRole("heading", { name: "Desk lamp" })).toBeInTheDocument();
    expect(screen.getByText("₹49.99")).toBeInTheDocument();
    fireEvent.click(screen.getByRole("button", { name: "Add to Cart" }));
    expect(cartMocks.addToCart).toHaveBeenCalledWith(expect.objectContaining({ id: 3 }));
  });
});

describe("Pagination", () => {
  it("calls page handler and disables previous on first page", () => {
    const onPageChange = vi.fn();
    render(<Pagination page={1} pageCount={3} pageSize={10} total={25} onPageChange={onPageChange}/>);
    expect(screen.getByText("1–10")).toBeInTheDocument();
    expect(screen.getByRole("button", { name: "Previous page" })).toBeDisabled();
    fireEvent.click(screen.getByRole("button", { name: "Next page" }));
    expect(onPageChange).toHaveBeenCalledWith(2);
  });
});

describe("RatingStars", () => {
  it("exposes a five-star rating and empty state accessibly", () => {
    const { rerender } = render(<RatingStars rating={4.5}/>);
    expect(screen.getByRole("img", { name: "Rated 4.5 out of 5" })).toBeInTheDocument();
    expect(screen.getAllByRole("img", { hidden: true })).toHaveLength(1);
    rerender(<RatingStars rating={0}/>);
    expect(screen.getByText("No ratings yet")).toBeInTheDocument();
  });
});

describe("RequireRole", () => {
  const app = <MemoryRouter initialEntries={["/protected"]}><Routes>
    <Route path="/protected" element={<RequireRole roles={["SELLER"]}/>}><Route index element={<p>Seller area</p>}/></Route>
    <Route path="/" element={<p>Home page</p>}/>
  </Routes></MemoryRouter>;
  it("renders for allowed role and redirects a disallowed role", () => {
    authMocks.value = { user: { email: "seller@example.com" }, role: "SELLER", isLoggedIn: true };
    const { unmount } = render(app);
    expect(screen.getByText("Seller area")).toBeInTheDocument();
    unmount();
    authMocks.value = { user: { email: "buyer@example.com" }, role: "BUYER", isLoggedIn: true };
    render(app);
    expect(screen.getByText("Home page")).toBeInTheDocument();
  });
});
