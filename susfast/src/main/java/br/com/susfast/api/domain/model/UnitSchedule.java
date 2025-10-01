package br.com.susfast.api.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(
        name = "unit_schedules",
        uniqueConstraints = @UniqueConstraint(columnNames = {"unit_id", "available_date"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnitSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unit_id", nullable = false)
    private Unit unit;

    @Column(name = "available_date", nullable = false)
    private LocalDate availableDate;

    @Column(nullable = false)
    private Integer capacity;
}