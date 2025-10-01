package br.com.susfast.api.domain.service;

import br.com.susfast.api.application.mappers.AuthUserMapper;
import br.com.susfast.api.domain.model.AuthUserEntity;
import br.com.susfast.api.domain.repository.AuthUserRepository;
import br.com.susfast.api.infra.security.AuthUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthUserServiceDomain {

    private final PasswordEncoder encoder;
    private final AuthUserRepository repo;

    public AuthUser findByUsername(String username) {
        return repo.findByUsername(username)
                .map(AuthUserMapper::toDomain)
                .orElse(null);
    }

    public boolean matches(String raw, String hash) {
        return encoder.matches(raw, hash);
    }

    public String encode(String raw) {
        return encoder.encode(raw);
    }

    public AuthUser save(AuthUser user) {
        AuthUserEntity saved = repo.save(AuthUserMapper.toEntity(user));
        return AuthUserMapper.toDomain(saved);
    }
}
