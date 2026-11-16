package tn.esprit.events.participant.event;

import tn.esprit.events.participant.entity.Tache;

public record ParticipantUpdatedEvent(String id, String nom, String prenom, Tache tache) {
}
