package EasyCart.Backend;

import EasyCart.Backend.dto.DeliveryAddress;
import EasyCart.Backend.entity.Cart;
import EasyCart.Backend.entity.CartItem;
import EasyCart.Backend.entity.Product;
import EasyCart.Backend.repository.CartItemRepository;
import EasyCart.Backend.repository.CartRepository;
import EasyCart.Backend.repository.UserRepository;
import EasyCart.Backend.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {
    private CartRepository carts;
    private CartItemRepository items;
    private OrderService service;

    @BeforeEach
    void setUp() {
        carts = mock(CartRepository.class);
        items = mock(CartItemRepository.class);
        service = new OrderService(carts, items, mock(UserRepository.class));
    }

    @Test
    void validatesCompleteAddressAndRejectsBlankFields() {
        service.validateAddress(address());
        assertEquals(400, assertThrows(ResponseStatusException.class,
                () -> service.validateAddress(new DeliveryAddress("Buyer", "123", "Street", "City", " ", "12345")))
                .getStatusCode().value());
        assertThrows(ResponseStatusException.class, () -> service.validateAddress(null));
    }

    @Test
    void rejectsAnEmptyCartAndCreatesOrdersForCartItems() {
        when(carts.findByBuyerEmailIgnoreCase("buyer@example.com")).thenReturn(Optional.empty());
        assertEquals(400, assertThrows(ResponseStatusException.class,
                () -> service.createOrders(address(), "buyer@example.com", "COD", "UNPAID")).getStatusCode().value());

        Cart cart = new Cart("buyer@example.com"); cart.setId(2L);
        when(carts.findByBuyerEmailIgnoreCase("buyer@example.com")).thenReturn(Optional.of(cart));
        when(items.findByCart_Id(2L)).thenReturn(List.of());
        assertEquals(400, assertThrows(ResponseStatusException.class,
                () -> service.createOrders(address(), "buyer@example.com", "COD", "UNPAID")).getStatusCode().value());

        Product product = new Product(); product.setId(9L); product.setProductName("Lamp"); product.setPrice(100.0); product.setStock(5); product.setGstRate(18.0);
        when(items.findByCart_Id(2L)).thenReturn(List.of(new CartItem(cart, product, 2)));
        var orders = service.createOrders(address(), "buyer@example.com", "COD", "UNPAID");
        assertEquals(1, orders.size());
        assertEquals("Lamp", orders.get(0).getProductName());
        assertEquals(200.0, orders.get(0).getSubtotal());
        assertEquals(40.0, orders.get(0).getDeliveryCharge());
        assertEquals("buyer@example.com", orders.get(0).getBuyerEmail());
    }

    private static DeliveryAddress address() {
        return new DeliveryAddress("Buyer", "9876543210", "1 Main Street", "Pune", "Maharashtra", "411001");
    }
}
