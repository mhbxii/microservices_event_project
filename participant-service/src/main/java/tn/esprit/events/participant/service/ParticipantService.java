package tn.esprit.events.participant.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.events.participant.dto.ParticipantRequest;
import tn.esprit.events.participant.dto.ParticipantResponse;
import tn.esprit.events.participant.entity.Participant;
import tn.esprit.events.participant.entity.Tache;
import tn.esprit.events.participant.repository.ParticipantRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParticipantService {

    private final ParticipantRepository repository;

    public ParticipantResponse create(ParticipantRequest request) {
        Participant p = Participant.builder()
                .nom(request.nom())
                .prenom(request.prenom())
                .tache(request.tache())
                .build();
        return toResponse(repository.save(p));
    }

    public List<ParticipantResponse> search(String nom, String prenom, Tache tache) {
        return repository.search(nom, prenom, tache).stream().map(this::toResponse).toList();
    }

    public ParticipantResponse findById(String id) {
        return toResponse(getOrThrow(id));
    }

    public ParticipantResponse update(String id, ParticipantRequest request) {
        Participant p = getOrThrow(id);
        p.setNom(request.nom());
        p.setPrenom(request.prenom());
        p.setTache(request.tache());
        return toResponse(repository.save(p));
    }

    public void delete(String id) {
        repository.delete(getOrThrow(id));
    }

    private Participant getOrThrow(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Participant not found: " + id));
    }

    private ParticipantResponse toResponse(Participant p) {
        return new ParticipantResponse(p.getId(), p.getNom(), p.getPrenom(), p.getTache());
    }
}
