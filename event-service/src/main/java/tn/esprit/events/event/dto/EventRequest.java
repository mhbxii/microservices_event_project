package tn.esprit.events.event.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EventRequest(
        @NotBlank String description,
        @NotNull LocalDate dateDebut,
        @NotNull LocalDate dateFin) {
}
