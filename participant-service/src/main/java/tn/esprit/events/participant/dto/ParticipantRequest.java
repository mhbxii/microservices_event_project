package tn.esprit.events.participant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tn.esprit.events.participant.entity.Tache;

public record ParticipantRequest(
        @NotBlank String nom,
        @NotBlank String prenom,
        @NotNull Tache tache) {
}
