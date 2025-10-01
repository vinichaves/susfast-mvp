package br.com.susfast.api.infra.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthUserService {
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // In-memory demo users
    // password for all = "123456"
    private final Map<String, AuthUser> users = Map.of(
            "patient", new AuthUser("patient", encode("123456"), "PATIENT", 1L, null),
            "pro", new AuthUser("pro", encode("123456"), "PROFESSIONAL", null, 1L),
            "admin", new AuthUser("admin", encode("123456"), "ADMIN", null, null)
    );

    private static String encode(String raw){ return new BCryptPasswordEncoder().encode(raw); }

    public AuthUser findByUsername(String username){
        return users.get(username);
    }

    public boolean matches(String raw, String hash){
        return encoder.matches(raw, hash);
    }
}
