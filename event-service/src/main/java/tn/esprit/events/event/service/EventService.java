package tn.esprit.events.event.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.events.event.dto.EventRequest;
import tn.esprit.events.event.dto.EventResponse;
import tn.esprit.events.event.entity.Event;
import tn.esprit.events.event.repository.EventRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository repository;

    public EventResponse create(EventRequest r) {
        checkDates(r);
        Event e = Event.builder()
                .description(r.description())
                .dateDebut(r.dateDebut())
                .dateFin(r.dateFin())
                .build();
        return toResponse(repository.save(e));
    }

    public List<EventResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public EventResponse findById(String id) {
        return toResponse(getOrThrow(id));
    }

    public EventResponse update(String id, EventRequest r) {
        checkDates(r);
        Event e = getOrThrow(id);
        e.setDescription(r.description());
        e.setDateDebut(r.dateDebut());
        e.setDateFin(r.dateFin());
        return toResponse(repository.save(e));
    }

    public void delete(String id) {
        repository.delete(getOrThrow(id));
    }

    private void checkDates(EventRequest r) {
        if (r.dateFin().isBefore(r.dateDebut())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "dateFin must not be before dateDebut");
        }
    }

    private Event getOrThrow(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Event not found: " + id));
    }

    private EventResponse toResponse(Event e) {
        return new EventResponse(e.getId(), e.getDescription(), e.getDateDebut(),
                e.getDateFin(), e.getCout(), e.getParticipantIds());
    }
}
