package tn.esprit.events.event.service;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.events.event.dto.EventRequest;
import tn.esprit.events.event.dto.EventResponse;
import tn.esprit.events.event.entity.Event;
import tn.esprit.events.event.repository.EventRepository;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class EventServiceTest {

    private final EventRepository repository = mock(EventRepository.class);
    private final EventService service = new EventService(repository);

    @Test
    void createSavesEventAndReturnsIt() {
        when(repository.save(any(Event.class))).thenAnswer(i -> i.getArgument(0));

        EventResponse r = service.create(new EventRequest("Mariage",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 2)));

        assertEquals("Mariage", r.description());
        assertEquals(LocalDate.of(2026, 12, 2), r.dateFin());
        assertTrue(r.participantIds().isEmpty());
    }

    @Test
    void createWithEndBeforeStartReturns400AndSavesNothing() {
        EventRequest bad = new EventRequest("Mariage",
                LocalDate.of(2026, 12, 5), LocalDate.of(2026, 12, 1));

        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> service.create(bad));

        assertEquals(400, ex.getStatusCode().value());
        verify(repository, never()).save(any());
    }
}
