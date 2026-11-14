package tn.esprit.events.event.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record LogisticsCreateRequest(
        @NotBlank String description,
        boolean reserve,
        @Min(0) double prixUnit,
        @Min(1) int quantite) {
}
