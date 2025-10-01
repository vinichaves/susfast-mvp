package br.com.susfast.api.application.dto;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SlotBulkCreateRequest {

    @NotNull
    private Long facilityId;

    @Size(min = 1)
    private List<SlotItemRequest> slots;
}