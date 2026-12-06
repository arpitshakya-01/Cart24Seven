package EasyCart.Backend;

import EasyCart.Backend.config.JwtService;
import EasyCart.Backend.dto.LoginRequest;
import EasyCart.Backend.dto.RegisterRequest;
import EasyCart.Backend.entity.User;
import EasyCart.Backend.repository.UserRepository;
import EasyCart.Backend.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AuthServiceTest {
    private UserRepository users;
    private PasswordEncoder passwords;
    private AuthenticationManager authenticationManager;
    private AuthService service;

    @BeforeEach
    void setUp() {
        users = mock(UserRepository.class);
        passwords = mock(PasswordEncoder.class);
        authenticationManager = mock(AuthenticationManager.class);
        service = new AuthService(users, passwords, authenticationManager,
                new JwtService("a-test-secret-with-at-least-32-bytes-long"));
    }

    @Test
    void registersNewBuyerWithNormalizedEmailAndEncodedPassword() {
        RegisterRequest request = new RegisterRequest();
        request.setName("  Buyer Name "); request.setEmail(" Buyer@Example.com "); request.setPassword("password123");
        when(passwords.encode("password123")).thenReturn("encoded");
        when(users.save(any(User.class))).thenAnswer(call -> call.getArgument(0));

        var result = service.register(request);

        assertEquals("buyer@example.com", result.getEmail());
        assertEquals("Buyer Name", result.getName());
        assertEquals("BUYER", result.getRole());
        verify(users).save(argThat(user -> user.getPassword().equals("encoded")));
    }

    @Test
    void rejectsDuplicateEmailDuringRegistration() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Buyer"); request.setEmail("buyer@example.com"); request.setPassword("password123");
        when(users.existsByEmailIgnoreCase("buyer@example.com")).thenReturn(true);
        assertEquals(409, assertThrows(ResponseStatusException.class, () -> service.register(request)).getStatusCode().value());
        verify(users, never()).save(any());
    }

    @Test
    void logsInAndRejectsWrongCredentials() {
        User user = new User(); user.setName("Buyer"); user.setEmail("buyer@example.com"); user.setPassword("$2a$hash");
        when(users.findByEmailIgnoreCase("buyer@example.com")).thenReturn(Optional.of(user));
        LoginRequest request = new LoginRequest(); request.setEmail("BUYER@example.com"); request.setPassword("correct");
        var result = service.login(request);
        assertEquals("BUYER", result.getRole());
        assertNotNull(result.getToken());

        doThrow(new BadCredentialsException("bad credentials")).when(authenticationManager).authenticate(any());
        request.setPassword("wrong");
        assertEquals(401, assertThrows(ResponseStatusException.class, () -> service.login(request)).getStatusCode().value());
    }
}
