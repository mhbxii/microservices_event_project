package tn.esprit.events.event.dto;

import tn.esprit.events.event.entity.Event;

import java.time.LocalDate;
import java.util.Set;

public record EventResponse(String id, String description, LocalDate dateDebut,
                            LocalDate dateFin, double cout, Set<String> participantIds) {

    public static EventResponse from(Event e) {
        return new EventResponse(e.getId(), e.getDescription(), e.getDateDebut(),
                e.getDateFin(), e.getCout(), e.getParticipantIds());
    }
}
