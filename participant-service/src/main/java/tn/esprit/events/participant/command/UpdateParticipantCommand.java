package tn.esprit.events.participant.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import tn.esprit.events.participant.entity.Tache;

public record UpdateParticipantCommand(@TargetAggregateIdentifier String id,
                                       String nom, String prenom, Tache tache) {
}
