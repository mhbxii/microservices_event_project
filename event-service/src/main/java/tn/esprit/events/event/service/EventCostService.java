package tn.esprit.events.event.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.events.event.client.LogisticsClient;
import tn.esprit.events.event.dto.EventResponse;
import tn.esprit.events.event.entity.Event;
import tn.esprit.events.event.repository.EventRepository;

@Service
@RequiredArgsConstructor
public class EventCostService {

    private final EventRepository repository;
    private final LogisticsClient logisticsClient;

    public EventResponse calculateCost(String eventId) {
        Event event = repository.findById(eventId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Event not found: " + eventId));
        double total = logisticsClient.find(eventId, true).stream()
                .mapToDouble(l -> l.prixUnit() * l.quantite())
                .sum();
        event.setCout(total);
        return EventResponse.from(repository.save(event));
    }
}
