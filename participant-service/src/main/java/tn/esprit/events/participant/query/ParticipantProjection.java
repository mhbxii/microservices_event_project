package tn.esprit.events.participant.query;

import lombok.RequiredArgsConstructor;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import tn.esprit.events.participant.dto.ParticipantResponse;
import tn.esprit.events.participant.dto.ParticipantListResponse;
import tn.esprit.events.participant.entity.Participant;
import tn.esprit.events.participant.event.ParticipantCreatedEvent;
import tn.esprit.events.participant.event.ParticipantDeletedEvent;
import tn.esprit.events.participant.event.ParticipantUpdatedEvent;
import tn.esprit.events.participant.repository.ParticipantRepository;

import java.util.List;
import java.util.Optional;

@Component
@ProcessingGroup("participant")
@RequiredArgsConstructor
public class ParticipantProjection {

    private final ParticipantRepository repository;

    // ---- events -> read model ----
    @EventHandler
    public void on(ParticipantCreatedEvent e) {
        repository.save(Participant.builder()
                .id(e.id()).nom(e.nom()).prenom(e.prenom()).tache(e.tache()).build());
    }

    @EventHandler
    public void on(ParticipantUpdatedEvent e) {
        repository.findById(e.id()).ifPresent(p -> {
            p.setNom(e.nom());
            p.setPrenom(e.prenom());
            p.setTache(e.tache());
            repository.save(p);
        });
    }

    @EventHandler
    public void on(ParticipantDeletedEvent e) {
        repository.deleteById(e.id());
    }

    // ---- queries -> read model ----
    @QueryHandler
    public Optional<ParticipantResponse> handle(FindParticipantByIdQuery q) {
        return repository.findById(q.id()).map(this::toResponse);
    }

    @QueryHandler
    public ParticipantListResponse handle(SearchParticipantsQuery q) {
        return new ParticipantListResponse(
                repository.search(q.nom(), q.prenom(), q.tache()).stream().map(this::toResponse).toList());
    }

    private ParticipantResponse toResponse(Participant p) {
        return new ParticipantResponse(p.getId(), p.getNom(), p.getPrenom(), p.getTache());
    }
}
