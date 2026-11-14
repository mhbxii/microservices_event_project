package tn.esprit.events.event.dto;

public record LogisticsClientResponse(String id, String description, boolean reserve,
                                      double prixUnit, int quantite, String eventId) {
}
