package tn.esprit.events.participant.command;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import tn.esprit.events.participant.entity.Tache;
import tn.esprit.events.participant.event.ParticipantCreatedEvent;
import tn.esprit.events.participant.event.ParticipantDeletedEvent;
import tn.esprit.events.participant.event.ParticipantUpdatedEvent;

/** WRITE MODEL: rebuilt from its events. Decides, then emits an event. */
@Aggregate
public class ParticipantAggregate {

    @AggregateIdentifier
    private String id;

    protected ParticipantAggregate() {
        // required by Axon to rebuild the aggregate from events
    }

    @CommandHandler
    public ParticipantAggregate(CreateParticipantCommand cmd) {
        requireValid(cmd.nom(), cmd.prenom(), cmd.tache());
        AggregateLifecycle.apply(new ParticipantCreatedEvent(cmd.id(), cmd.nom(), cmd.prenom(), cmd.tache()));
    }

    @CommandHandler
    public void handle(UpdateParticipantCommand cmd) {
        requireValid(cmd.nom(), cmd.prenom(), cmd.tache());
        AggregateLifecycle.apply(new ParticipantUpdatedEvent(id, cmd.nom(), cmd.prenom(), cmd.tache()));
    }

    @CommandHandler
    public void handle(DeleteParticipantCommand cmd) {
        AggregateLifecycle.apply(new ParticipantDeletedEvent(id));
    }

    @EventSourcingHandler
    void on(ParticipantCreatedEvent event) {
        this.id = event.id();
    }

    @EventSourcingHandler
    void on(ParticipantDeletedEvent event) {
        AggregateLifecycle.markDeleted();   // any later command on this id is refused
    }

    private static void requireValid(String nom, String prenom, Tache tache) {
        if (nom == null || nom.isBlank() || prenom == null || prenom.isBlank() || tache == null) {
            throw new IllegalArgumentException("nom, prenom and tache are required");
        }
    }
}
