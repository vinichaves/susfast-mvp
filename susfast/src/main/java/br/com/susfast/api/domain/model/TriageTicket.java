package br.com.susfast.api.domain.model;

import jakarta.persistence.*;
import lombok.*;
import com.vladmihalcea.hibernate.type.json.JsonType;
import org.hibernate.annotations.Type;

import java.time.LocalDateTime;
import java.util.Map;

@Entity
@Table(name = "triage_ticket")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TriageTicket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "facility_id")
    private Facility facility;

    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> symptoms;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    private Integer score;

    @Enumerated(EnumType.STRING)
    private TriageStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
