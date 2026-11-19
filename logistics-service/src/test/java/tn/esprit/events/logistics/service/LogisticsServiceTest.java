package tn.esprit.events.logistics.service;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.events.logistics.dto.LogisticsRequest;
import tn.esprit.events.logistics.dto.LogisticsResponse;
import tn.esprit.events.logistics.entity.Logistics;
import tn.esprit.events.logistics.repository.LogisticsRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class LogisticsServiceTest {

    private final LogisticsRepository repository = mock(LogisticsRepository.class);
    private final LogisticsService service = new LogisticsService(repository);

    private static Logistics item(boolean reserve) {
        return Logistics.builder().id("l1").description("Chaises").reserve(reserve)
                .prixUnit(10.0).quantite(2).eventId("e1").build();
    }

    @Test
    void createSavesAndMapsResponse() {
        when(repository.save(any(Logistics.class))).thenAnswer(i -> i.getArgument(0));

        LogisticsResponse r = service.create(new LogisticsRequest("Chaises", true, 10.0, 2, "e1"));

        assertEquals("Chaises", r.description());
        assertTrue(r.reserve());
        assertEquals("e1", r.eventId());
    }

    @Test
    void findByReserveAloneUsesReserveFilter() {
        when(repository.findByReserve(false)).thenReturn(List.of(item(false)));

        List<LogisticsResponse> list = service.find(null, false);

        assertEquals(1, list.size());
        verify(repository, never()).findAll();
    }

    @Test
    void findByEventAndReserveUsesCombinedFilter() {
        when(repository.findByEventIdAndReserve("e1", true)).thenReturn(List.of(item(true)));

        assertEquals(1, service.find("e1", true).size());
        verify(repository).findByEventIdAndReserve("e1", true);
    }

    @Test
    void findByIdMissingReturns404() {
        when(repository.findById("x")).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> service.findById("x"));
        assertEquals(404, ex.getStatusCode().value());
    }
}
