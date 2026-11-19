package tn.esprit.events.participant.controller;

import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.events.participant.dto.ParticipantResponse;
import tn.esprit.events.participant.dto.ParticipantListResponse;
import tn.esprit.events.participant.entity.Tache;
import tn.esprit.events.participant.query.FindParticipantByIdQuery;
import tn.esprit.events.participant.query.SearchParticipantsQuery;

import java.util.List;

/** QUERY SIDE: GET only asks Axon; the projector answers from MySQL. */
@RestController
@RequestMapping("/participants")
@RequiredArgsConstructor
public class ParticipantQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public List<ParticipantResponse> search(@RequestParam(required = false) String nom,
                                            @RequestParam(required = false) String prenom,
                                            @RequestParam(required = false) Tache tache) {
        return queryGateway.query(new SearchParticipantsQuery(nom, prenom, tache),
                ResponseTypes.instanceOf(ParticipantListResponse.class)).join().items();
    }

    @GetMapping("/{id}")
    public ParticipantResponse findById(@PathVariable String id) {
        return queryGateway.query(new FindParticipantByIdQuery(id),
                        ResponseTypes.optionalInstanceOf(ParticipantResponse.class))
                .join()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Participant not found: " + id));
    }
}
