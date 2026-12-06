package EasyCart.Backend;

import EasyCart.Backend.dto.RegisterRequest;
import EasyCart.Backend.config.JwtFilter;
import EasyCart.Backend.config.JwtService;
import EasyCart.Backend.exception.GlobalExceptionHandler;
import EasyCart.Backend.exception.ProductNotFoundException;
import EasyCart.Backend.repository.UserRepository;
import jakarta.validation.Valid;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = GlobalExceptionHandlerWebMvcTest.FailureController.class)
@Import({GlobalExceptionHandler.class, GlobalExceptionHandlerWebMvcTest.FailureController.class, JwtFilter.class, JwtService.class})
@AutoConfigureMockMvc(addFilters = false)
@org.springframework.test.context.TestPropertySource(properties = "app.jwt.secret=review-2-test-secret-with-at-least-32-bytes-long")
class GlobalExceptionHandlerWebMvcTest {
    @Autowired MockMvc mvc;
    @MockBean UserRepository users;

    @Test
    void serializesNotFoundValidationAndUnexpectedErrorsWithoutStackTrace() throws Exception {
        mvc.perform(get("/test/not-found"))
                .andExpect(status().isNotFound()).andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.status").value(404)).andExpect(jsonPath("$.error").value("Product Not Found"));
        mvc.perform(post("/test/validate").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"email\":\"bad\",\"password\":\"x\"}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.messages.email").exists());
        mvc.perform(get("/test/error"))
                .andExpect(status().isInternalServerError()).andExpect(jsonPath("$.stackTrace").doesNotExist());
    }

    @RestController
    public static class FailureController {
        @GetMapping("/test/not-found") public void notFound() { throw new ProductNotFoundException("not found"); }
        @GetMapping("/test/error") public void error() { throw new IllegalStateException("unexpected"); }
        @PostMapping("/test/validate") public String validate(@Valid @RequestBody RegisterRequest request) { return request.getName(); }
    }
}
