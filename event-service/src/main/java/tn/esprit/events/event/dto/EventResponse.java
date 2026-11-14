package tn.esprit.events.event.dto;

import java.time.LocalDate;
import java.util.Set;

public record EventResponse(String id, String description, LocalDate dateDebut,
                            LocalDate dateFin, double cout, Set<String> participantIds) {
}
