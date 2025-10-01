package br.com.susfast.api.domain.service;

import br.com.susfast.api.application.LoginResponse;
import br.com.susfast.api.application.dto.LoginRequest;
import br.com.susfast.api.application.dto.RegisterRequest;
import br.com.susfast.api.application.dto.RegisterResponse;
import br.com.susfast.api.infra.exception.InvalidCredentialsException;
import br.com.susfast.api.infra.exception.UsernameAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import br.com.susfast.api.infra.security.AuthUser;
import br.com.susfast.api.infra.security.JwtService;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthUserServiceDomain users;
    private final JwtService jwt;

    public LoginResponse login(LoginRequest req) {
        AuthUser u = users.findByUsername(req.username());
        if (u == null || !users.matches(req.password(), u.passwordHash())) {
            throw new InvalidCredentialsException();
        }

        String token = generateToken(u);
        return new LoginResponse(token, u.role(), u.patientId(), u.professionalId());
    }

    public RegisterResponse register(RegisterRequest req) {
        if (users.findByUsername(req.username()) != null) {
            throw new UsernameAlreadyExistsException(req.username());
        }

        String hash = users.encode(req.password());

        AuthUser newUser = new AuthUser(
                req.username(),
                hash,
                req.role(),
                req.patientId(),
                req.professionalId()
        );

        AuthUser saved = users.save(newUser);

        String token = generateToken(saved);
        return new RegisterResponse(
                saved.username(),
                saved.role(),
                saved.patientId(),
                saved.professionalId(),
                token
        );
    }

    private String generateToken(AuthUser u) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", u.role());
        claims.put("patientId", u.patientId());
        claims.put("professionalId", u.professionalId());
        return jwt.generate(u.username(), claims);
    }
}