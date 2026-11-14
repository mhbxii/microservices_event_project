package tn.esprit.events.logistics.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record LogisticsRequest(
        @NotBlank String description,
        boolean reserve,
        @Min(0) double prixUnit,
        @Min(1) int quantite,
        @NotBlank String eventId) {
}
