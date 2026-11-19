package tn.esprit.events.event.service;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.events.event.dto.EventCostResponse;
import tn.esprit.events.event.dto.LogisticsClientResponse;
import tn.esprit.events.event.repository.EventRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EventCostServiceTest {

    private final EventRepository repository = mock(EventRepository.class);
    private final LogisticsLookup logisticsLookup = mock(LogisticsLookup.class);
    private final EventCostService service = new EventCostService(repository, logisticsLookup);

    @Test
    void costIsSumOfPriceTimesQuantityOfReservedLogistics() {
        when(repository.existsById("e1")).thenReturn(true);
        when(logisticsLookup.find("e1", true)).thenReturn(List.of(
                new LogisticsClientResponse("l1", "Chaises", true, 10.0, 2, "e1"),
                new LogisticsClientResponse("l2", "Tables", true, 5.0, 3, "e1")));

        EventCostResponse r = service.calculateCost("e1");

        assertEquals("e1", r.eventId());
        assertEquals(35.0, r.cout(), 0.001);   // 10*2 + 5*3
    }

    @Test
    void costOfUnknownEventReturns404WithoutCallingLogistics() {
        when(repository.existsById("x")).thenReturn(false);

        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> service.calculateCost("x"));

        assertEquals(404, ex.getStatusCode().value());
        verifyNoInteractions(logisticsLookup);
    }
}
