package tn.esprit.events.participant.command;

import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.events.participant.entity.Tache;
import tn.esprit.events.participant.event.ParticipantCreatedEvent;
import tn.esprit.events.participant.event.ParticipantUpdatedEvent;

class ParticipantAggregateTest {

    private AggregateTestFixture<ParticipantAggregate> fixture;

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(ParticipantAggregate.class);
    }

    @Test
    void createEmitsCreatedEvent() {
        fixture.givenNoPriorActivity()
                .when(new CreateParticipantCommand("p1", "Ben", "Ali", Tache.INVITE))
                .expectSuccessfulHandlerExecution()
                .expectEvents(new ParticipantCreatedEvent("p1", "Ben", "Ali", Tache.INVITE));
    }

    @Test
    void createWithBlankNameIsRejected() {
        fixture.givenNoPriorActivity()
                .when(new CreateParticipantCommand("p1", " ", "Ali", Tache.INVITE))
                .expectException(IllegalArgumentException.class)
                .expectNoEvents();
    }

    @Test
    void updateEmitsUpdatedEvent() {
        fixture.given(new ParticipantCreatedEvent("p1", "Ben", "Ali", Tache.INVITE))
                .when(new UpdateParticipantCommand("p1", "Sara", "Ali", Tache.SERVEUR))
                .expectEvents(new ParticipantUpdatedEvent("p1", "Sara", "Ali", Tache.SERVEUR));
    }
}
