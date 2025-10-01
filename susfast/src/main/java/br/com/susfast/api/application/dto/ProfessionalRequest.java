package br.com.susfast.api.application.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfessionalRequest {
    @NotBlank
    @Size(max = 120)
    private String name;

    @Size(max = 100)
    private String specialty;

    @Size(max = 50)
    private String crmCns;

    private Long facilityId;
}