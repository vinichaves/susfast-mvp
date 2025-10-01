package br.com.susfast.api.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "units")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Unit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 20)
    private String cnpj;

    @Column(length = 100)
    private String city;

    @Column(length = 2)
    private String uf;

    @Column(nullable = false)
    private boolean telemedicine;
}