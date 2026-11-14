package tn.esprit.events.event.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.events.event.dto.EventCostResponse;
import tn.esprit.events.event.service.EventCostService;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventCostController {

    private final EventCostService service;

    @GetMapping("/{eventId}/cost")
    public EventCostResponse cost(@PathVariable String eventId) {
        return service.calculateCost(eventId);
    }
}
