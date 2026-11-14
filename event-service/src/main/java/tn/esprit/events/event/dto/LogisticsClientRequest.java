package tn.esprit.events.event.dto;

public record LogisticsClientRequest(String description, boolean reserve,
                                     double prixUnit, int quantite, String eventId) {
}
