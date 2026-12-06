package EasyCart.Backend;

import EasyCart.Backend.controller.ProductController;
import EasyCart.Backend.entity.Product;
import EasyCart.Backend.repository.CategoryRepository;
import EasyCart.Backend.repository.ProductRepository;
import EasyCart.Backend.repository.UserRepository;
import EasyCart.Backend.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductBinControllerTest {
    private ProductService productService;
    private ProductRepository productRepository;
    private ProductController controller;

    @BeforeEach
    void setUp() {
        productService = mock(ProductService.class);
        productRepository = mock(ProductRepository.class);
        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));
        controller = new ProductController(productService, productRepository, mock(CategoryRepository.class), mock(UserRepository.class));
    }

    @Test
    void sellerCanMoveTheirOwnProductToBin() {
        Product product = product("seller@example.com");
        when(productService.getProductById(7L)).thenReturn(product);

        var response = controller.deleteProduct(7L, auth("seller@example.com", "SELLER"));

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(product.isDeleted());
        assertFalse(product.isDeletedByAdmin());
        verify(productRepository).save(product);
    }

    @Test
    void sellerCannotMoveAnotherSellersProductToBin() {
        when(productService.getProductById(7L)).thenReturn(product("owner@example.com"));

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> controller.deleteProduct(7L, auth("other@example.com", "SELLER")));

        assertEquals(HttpStatus.FORBIDDEN, error.getStatusCode());
        verifyNoInteractions(productRepository);
    }

    @Test
    void adminDeletedProductCanOnlyBeRestoredByAdmin() {
        Product product = product("seller@example.com");
        product.setDeleted(true);
        product.setDeletedByAdmin(true);
        when(productService.getProductById(7L)).thenReturn(product);

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> controller.restoreProduct(7L, auth("seller@example.com", "SELLER")));
        assertEquals(HttpStatus.FORBIDDEN, error.getStatusCode());

        var response = controller.restoreProduct(7L, auth("admin@example.com", "ADMIN"));
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertFalse(product.isDeleted());
        assertFalse(product.isDeletedByAdmin());
        verify(productRepository).save(product);
    }

    private static Product product(String seller) {
        Product product = new Product();
        product.setId(7L);
        product.setSellerEmail(seller);
        return product;
    }

    private static UsernamePasswordAuthenticationToken auth(String email, String role) {
        return new UsernamePasswordAuthenticationToken(email, "", List.of(new SimpleGrantedAuthority("ROLE_" + role)));
    }
}

