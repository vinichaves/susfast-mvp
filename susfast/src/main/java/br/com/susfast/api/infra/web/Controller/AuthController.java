package br.com.susfast.api.infra.web.Controller;

import br.com.susfast.api.application.LoginResponse;
import br.com.susfast.api.application.dto.LoginRequest;
import br.com.susfast.api.application.dto.RegisterRequest;
import br.com.susfast.api.application.dto.RegisterResponse;
import br.com.susfast.api.domain.service.AuthService;
import br.com.susfast.api.infra.exception.InvalidCredentialsException;
import br.com.susfast.api.infra.exception.UsernameAlreadyExistsException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    public record LoginHttpRequest(@NotBlank String username, @NotBlank String password) {}

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid LoginHttpRequest body) {
        try {
            LoginResponse resp = service.login(new LoginRequest(body.username(), body.password()));
            return ResponseEntity.ok(resp);
        } catch (InvalidCredentialsException e) {
            return ResponseEntity.status(401).body(
                    java.util.Map.of("error","invalid_credentials","message","Usuário ou senha inválidos")
            );
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterRequest req) {
        try {
            RegisterResponse resp = service.register(req);
            return ResponseEntity.status(201).body(resp);
        } catch (UsernameAlreadyExistsException e) {
            return ResponseEntity.status(409).body(
                    java.util.Map.of("error","username_conflict","message", e.getMessage())
            );
        }
    }
}