package tn.esprit.events.participant.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteParticipantCommand(@TargetAggregateIdentifier String id) {
}
