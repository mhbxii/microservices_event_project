package tn.esprit.events.logistics.dto;

public record LogisticsResponse(String id, String description, boolean reserve,
                                double prixUnit, int quantite, String eventId) {
}
