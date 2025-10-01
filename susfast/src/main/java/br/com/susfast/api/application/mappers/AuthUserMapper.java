package br.com.susfast.api.application.mappers;

import br.com.susfast.api.domain.model.AuthUserEntity;
import br.com.susfast.api.infra.security.AuthUser;

public final class AuthUserMapper {
    private AuthUserMapper() {}

    public static AuthUser toDomain(AuthUserEntity e) {
        if (e == null) return null;
        return new AuthUser(
                e.getUsername(),
                e.getPasswordHash(),
                e.getRole(),
                e.getPatientId(),
                e.getProfessionalId()
        );
    }

    public static AuthUserEntity toEntity(AuthUser u) {
        if (u == null) return null;
        return AuthUserEntity.builder()
                .username(u.username())
                .passwordHash(u.passwordHash())
                .role(u.role())
                .patientId(u.patientId())
                .professionalId(u.professionalId())
                .build();
    }
}
