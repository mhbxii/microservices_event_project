package tn.esprit.events.participant.dto;

import tn.esprit.events.participant.entity.Tache;

public record ParticipantResponse(String id, String nom, String prenom, Tache tache) {
}
