package tn.esprit.events.participant.event;

import tn.esprit.events.participant.entity.Tache;

public record ParticipantCreatedEvent(String id, String nom, String prenom, Tache tache) {
}
