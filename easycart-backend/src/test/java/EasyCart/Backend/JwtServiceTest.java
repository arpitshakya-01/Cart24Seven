package EasyCart.Backend;

import EasyCart.Backend.config.JwtService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {
    private static final String SECRET = "a-test-secret-with-at-least-32-bytes-long";
    private final JwtService jwt = new JwtService(SECRET);

    @Test
    void generatesAndExtractsEmailAndRoleAndValidatesMatchingEmail() {
        String token = jwt.generateToken("buyer@example.com", "BUYER");
        assertEquals("buyer@example.com", jwt.extractEmail(token));
        assertEquals("BUYER", jwt.extractRole(token));
        assertTrue(jwt.isTokenValid(token, "BUYER@example.com"));
        assertFalse(jwt.isTokenValid(token, "someone-else@example.com"));
    }

    @Test
    void rejectsTamperedAndExpiredTokens() {
        String valid = jwt.generateToken("buyer@example.com", "BUYER");
        String[] parts = valid.split("\\.");
        parts[2] = (parts[2].startsWith("a") ? "b" : "a") + parts[2].substring(1);
        String tampered = String.join(".", parts);
        assertThrows(RuntimeException.class, () -> jwt.isTokenValid(tampered, "buyer@example.com"));

        var key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
        String expired = Jwts.builder().setSubject("buyer@example.com")
                .setIssuedAt(new Date(System.currentTimeMillis() - 20_000))
                .setExpiration(new Date(System.currentTimeMillis() - 10_000))
                .signWith(key, SignatureAlgorithm.HS256).compact();
        assertThrows(RuntimeException.class, () -> jwt.isTokenValid(expired, "buyer@example.com"));
    }
}
