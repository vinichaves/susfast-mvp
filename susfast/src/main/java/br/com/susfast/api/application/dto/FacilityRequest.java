package br.com.susfast.api.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacilityRequest {
    @NotBlank
    @Size(max = 150)
    private String name;

    @Size(max = 20)
    private String cnes;

    @Size(max = 200)
    private String address;

    @Size(max = 100)
    private String city;

    @Size(max = 2)
    private String uf;

    private Double latitude;
    private Double longitude;
}
