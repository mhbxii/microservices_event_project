package tn.esprit.events.event.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.events.event.dto.EventResponse;
import tn.esprit.events.event.dto.LogisticsClientRequest;
import tn.esprit.events.event.dto.LogisticsClientResponse;
import tn.esprit.events.event.dto.LogisticsCreateRequest;
import tn.esprit.events.event.entity.Event;
import tn.esprit.events.event.repository.EventRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventAssociationService {

    private final EventRepository repository;
    private final ParticipantLookup participantLookup;
    private final LogisticsLookup logisticsLookup;

    public EventResponse addParticipant(String eventId, String participantId) {
        Event event = getEvent(eventId);
        if (participantLookup.findById(participantId).isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Participant not found: " + participantId);
        }
        event.getParticipantIds().add(participantId);
        return EventResponse.from(repository.save(event));
    }

    public LogisticsClientResponse addLogistics(String eventId, LogisticsCreateRequest r) {
        getEvent(eventId);
        return logisticsLookup.create(new LogisticsClientRequest(
                r.description(), r.reserve(), r.prixUnit(), r.quantite(), eventId));
    }

    public List<LogisticsClientResponse> reservedLogistics(LocalDate from, LocalDate to) {
        return repository.findByDateDebutBetween(from, to).stream()
                .flatMap(e -> logisticsLookup.find(e.getId(), true).stream())
                .toList();
    }

    private Event getEvent(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Event not found: " + id));
    }
}
