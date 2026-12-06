package EasyCart.Backend;
import EasyCart.Backend.config.JwtFilter;
import EasyCart.Backend.config.JwtService;
import EasyCart.Backend.config.SecurityConfig;
import EasyCart.Backend.controller.AuthController;
import EasyCart.Backend.dto.AuthResponse;
import EasyCart.Backend.repository.UserRepository;
import EasyCart.Backend.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(controllers = AuthController.class)
@Import({SecurityConfig.class, JwtFilter.class, JwtService.class})
@TestPropertySource(properties = "app.jwt.secret=review-2-test-secret-with-at-least-32-bytes-long")
class AuthControllerWebMvcTest {
 @Autowired MockMvc mvc;
 @MockBean AuthService authService;
 @MockBean UserRepository users;
 @Test void acceptsValidLoginBody() throws Exception {
  when(authService.login(any())).thenReturn(new AuthResponse("token", "Buyer", "buyer@example.com", "BUYER", "/"));
  mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content("{\"email\":\"buyer@example.com\",\"password\":\"secret\"}"))
   .andExpect(status().isOk()).andExpect(jsonPath("$.email").value("buyer@example.com")).andExpect(jsonPath("$.role").value("BUYER"));
 }
 @Test void rejectsInvalidRegistrationBodyWithValidationDetails() throws Exception {
  mvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"\",\"email\":\"bad\",\"password\":\"x\"}"))
   .andExpect(status().isBadRequest()).andExpect(jsonPath("$.status").value(400)).andExpect(jsonPath("$.error").value("Validation Failed")).andExpect(jsonPath("$.messages.email").exists());
 }
}
