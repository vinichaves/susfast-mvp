package br.com.susfast.api.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "auth_user")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AuthUserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String username;

    @Column(name = "password_hash", nullable=false)
    private String passwordHash;

    @Column(nullable=false)
    private String role; // "ADMIN", "PROFESSIONAL", "PATIENT"

    private Long patientId;
    private Long professionalId;
}