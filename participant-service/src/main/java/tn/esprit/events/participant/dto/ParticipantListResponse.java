package tn.esprit.events.participant.dto;

import java.util.List;

/** Wrapper: a plain object serializes reliably through Axon, a bare generic List does not. */
public record ParticipantListResponse(List<ParticipantResponse> items) {
}
