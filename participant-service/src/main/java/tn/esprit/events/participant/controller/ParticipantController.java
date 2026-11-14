package tn.esprit.events.participant.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.events.participant.dto.ParticipantRequest;
import tn.esprit.events.participant.dto.ParticipantResponse;
import tn.esprit.events.participant.entity.Tache;
import tn.esprit.events.participant.service.ParticipantService;

import java.util.List;

@RestController
@RequestMapping("/participants")
@RequiredArgsConstructor
public class ParticipantController {

    private final ParticipantService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ParticipantResponse create(@Valid @RequestBody ParticipantRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<ParticipantResponse> search(@RequestParam(required = false) String nom,
                                            @RequestParam(required = false) String prenom,
                                            @RequestParam(required = false) Tache tache) {
        return service.search(nom, prenom, tache);
    }

    @GetMapping("/{id}")
    public ParticipantResponse findById(@PathVariable String id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public ParticipantResponse update(@PathVariable String id,
                                      @Valid @RequestBody ParticipantRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
