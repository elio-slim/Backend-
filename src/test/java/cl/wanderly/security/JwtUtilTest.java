package cl.wanderly.security;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {
    private static final String SECRET = "WanderlyTestSecretKeyAtLeast32BytesLong!";

    @Test
    void accessTokenIsNotAcceptedAsRefreshToken() {
        JwtUtil jwt = new JwtUtil(SECRET, 60_000);
        String access = jwt.generar("cliente@wanderly.cl", "CLIENTE");
        assertTrue(jwt.validarAccess(access));
        assertFalse(jwt.validarRefresh(access, 0));
    }

    @Test
    void refreshTokenRequiresCurrentVersionAndCanBeRotated() {
        JwtUtil jwt = new JwtUtil(SECRET, 60_000);
        String refresh = jwt.generarRefresh("cliente@wanderly.cl", "CLIENTE", 4);
        assertTrue(jwt.validarRefresh(refresh, 4));
        assertFalse(jwt.validarRefresh(refresh, 5));
        assertFalse(jwt.validarAccess(refresh));
    }

    @Test
    void rejectsSecretsShorterThanThirtyTwoBytes() {
        assertThrows(IllegalArgumentException.class, () -> new JwtUtil("short-secret", 60_000));
    }
}
