package tn.esprit.events.event.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.events.event.dto.EventResponse;
import tn.esprit.events.event.service.EventCostService;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventCostController {

    private final EventCostService service;

    @PostMapping("/{eventId}/cost")
    public EventResponse calculateCost(@PathVariable String eventId) {
        return service.calculateCost(eventId);
    }
}
