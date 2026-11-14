package tn.esprit.events.event.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.events.event.dto.EventResponse;
import tn.esprit.events.event.dto.LogisticsClientResponse;
import tn.esprit.events.event.dto.LogisticsCreateRequest;
import tn.esprit.events.event.service.EventAssociationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventAssociationController {

    private final EventAssociationService service;

    @PostMapping("/{eventId}/participants/{participantId}")
    public EventResponse addParticipant(@PathVariable String eventId,
                                        @PathVariable String participantId) {
        return service.addParticipant(eventId, participantId);
    }

    @PostMapping("/{eventId}/logistics")
    @ResponseStatus(HttpStatus.CREATED)
    public LogisticsClientResponse addLogistics(@PathVariable String eventId,
                                                @Valid @RequestBody LogisticsCreateRequest request) {
        return service.addLogistics(eventId, request);
    }

    @GetMapping("/logistics/reserved")
    public List<LogisticsClientResponse> reservedLogistics(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return service.reservedLogistics(from, to);
    }
}
