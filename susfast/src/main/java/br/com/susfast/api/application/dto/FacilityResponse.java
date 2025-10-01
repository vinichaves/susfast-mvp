package br.com.susfast.api.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacilityResponse {
    private Long id;
    private String name;
    private String cnes;
    private String address;
    private String city;
    private String uf;
    private Double latitude;
    private Double longitude;
}