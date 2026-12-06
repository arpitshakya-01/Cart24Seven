package EasyCart.Backend;
import EasyCart.Backend.config.JwtFilter;
import EasyCart.Backend.config.JwtService;
import EasyCart.Backend.entity.User;
import EasyCart.Backend.repository.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class JwtFilterTest {
 private final UserRepository users = mock(UserRepository.class);
 private final JwtService jwt = new JwtService("review-2-test-secret-with-at-least-32-bytes-long");
 private final JwtFilter filter = new JwtFilter(jwt, users);
 @AfterEach void clearContext() { SecurityContextHolder.clearContext(); }
 @Test void validTokenSetsUserAndRoleAuthentication() throws Exception {
  User user = new User(); user.setEmail("seller@example.com"); user.setRole("SELLER");
  when(users.findByEmailIgnoreCase("seller@example.com")).thenReturn(Optional.of(user));
  MockHttpServletRequest request = new MockHttpServletRequest(); request.addHeader("Authorization", "Bearer " + jwt.generateToken(user.getEmail(), "SELLER"));
  filter.doFilter(request, new MockHttpServletResponse(), new MockFilterChain());
  assertEquals("seller@example.com", SecurityContextHolder.getContext().getAuthentication().getName());
  assertTrue(SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_SELLER")));
 }
 @Test void invalidOrMissingTokenDoesNotAuthenticate() throws Exception {
  MockHttpServletRequest request = new MockHttpServletRequest(); request.addHeader("Authorization", "Bearer invalid-token");
  filter.doFilter(request, new MockHttpServletResponse(), new MockFilterChain()); assertNull(SecurityContextHolder.getContext().getAuthentication());
  SecurityContextHolder.clearContext(); filter.doFilter(new MockHttpServletRequest(), new MockHttpServletResponse(), new MockFilterChain());
  assertNull(SecurityContextHolder.getContext().getAuthentication()); verifyNoInteractions(users);
 }
}
