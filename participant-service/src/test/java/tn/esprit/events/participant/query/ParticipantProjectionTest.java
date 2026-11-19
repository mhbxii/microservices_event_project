package tn.esprit.events.participant.query;

import org.junit.jupiter.api.Test;
import tn.esprit.events.participant.dto.ParticipantListResponse;
import tn.esprit.events.participant.entity.Participant;
import tn.esprit.events.participant.entity.Tache;
import tn.esprit.events.participant.repository.ParticipantRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ParticipantProjectionTest {

    private final ParticipantRepository repository = mock(ParticipantRepository.class);
    private final ParticipantProjection projection = new ParticipantProjection(repository);

    @Test
    void searchWrapsMappedParticipants() {
        Participant p = Participant.builder().id("p1").nom("Ben").prenom("Ali").tache(Tache.INVITE).build();
        when(repository.search(null, null, null)).thenReturn(List.of(p));

        ParticipantListResponse result = projection.handle(new SearchParticipantsQuery(null, null, null));

        assertEquals(1, result.items().size());
        assertEquals("p1", result.items().get(0).id());
        assertEquals("Ben", result.items().get(0).nom());
    }
}
