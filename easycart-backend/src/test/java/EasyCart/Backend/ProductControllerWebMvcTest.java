package EasyCart.Backend;
import EasyCart.Backend.config.JwtFilter;
import EasyCart.Backend.config.JwtService;
import EasyCart.Backend.config.SecurityConfig;
import EasyCart.Backend.controller.AdminUserController;
import EasyCart.Backend.controller.ProductController;
import EasyCart.Backend.repository.CategoryRepository;
import EasyCart.Backend.repository.ProductRepository;
import EasyCart.Backend.repository.UserRepository;
import EasyCart.Backend.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@WebMvcTest(controllers = {ProductController.class, AdminUserController.class})
@Import({SecurityConfig.class, JwtFilter.class, JwtService.class})
@TestPropertySource(properties = "app.jwt.secret=review-2-test-secret-with-at-least-32-bytes-long")
class ProductControllerWebMvcTest {
 @Autowired MockMvc mvc;
 @MockBean ProductService products;
 @MockBean ProductRepository productRepository;
 @MockBean CategoryRepository categories;
 @MockBean UserRepository users;
 @Test void publicProductListWorksWithoutToken() throws Exception {
  when(products.getAllProducts()).thenReturn(List.of()); mvc.perform(get("/api/products")).andExpect(status().isOk());
 }
 @Test void protectsWriteAndAdminListEndpointsByRole() throws Exception {
  mvc.perform(post("/api/products").contentType("application/json").content("{}")).andExpect(status().isUnauthorized());
  mvc.perform(post("/api/products").with(user("buyer").roles("BUYER")).contentType("application/json").content("{}")).andExpect(status().isForbidden());
  mvc.perform(get("/api/products/admin/all").with(user("buyer").roles("BUYER"))).andExpect(status().isForbidden());
  when(products.getAllProducts()).thenReturn(List.of()); mvc.perform(get("/api/products/admin/all").with(user("admin").roles("ADMIN"))).andExpect(status().isOk());
  when(users.findAll()).thenReturn(List.of());
  mvc.perform(get("/api/admin/users").with(user("buyer").roles("BUYER"))).andExpect(status().isForbidden());
  mvc.perform(get("/api/admin/users").with(user("admin").roles("ADMIN"))).andExpect(status().isOk());
 }
}
