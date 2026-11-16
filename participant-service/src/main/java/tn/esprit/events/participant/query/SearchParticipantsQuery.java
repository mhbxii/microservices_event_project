package tn.esprit.events.participant.query;

import tn.esprit.events.participant.entity.Tache;

public record SearchParticipantsQuery(String nom, String prenom, Tache tache) {
}
