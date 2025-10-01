package br.com.susfast.api.application.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SlotItemRequest {

    @NotNull
    private OffsetDateTime start;

    @NotNull
    private OffsetDateTime end;
}