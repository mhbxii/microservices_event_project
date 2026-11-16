package tn.esprit.events.participant.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.events.participant.command.CreateParticipantCommand;
import tn.esprit.events.participant.command.DeleteParticipantCommand;
import tn.esprit.events.participant.command.UpdateParticipantCommand;
import tn.esprit.events.participant.dto.ParticipantRequest;
import tn.esprit.events.participant.dto.ParticipantResponse;
import tn.esprit.events.participant.query.FindParticipantByIdQuery;

import java.util.UUID;

/** COMMAND SIDE: POST / PUT / DELETE only send commands to Axon. */
@RestController
@RequestMapping("/participants")
@RequiredArgsConstructor
public class ParticipantCommandController {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ParticipantResponse create(@Valid @RequestBody ParticipantRequest r) {
        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreateParticipantCommand(id, r.nom(), r.prenom(), r.tache()));
        return new ParticipantResponse(id, r.nom(), r.prenom(), r.tache());
    }

    @PutMapping("/{id}")
    public ParticipantResponse update(@PathVariable String id, @Valid @RequestBody ParticipantRequest r) {
        requireExists(id);
        commandGateway.sendAndWait(new UpdateParticipantCommand(id, r.nom(), r.prenom(), r.tache()));
        return new ParticipantResponse(id, r.nom(), r.prenom(), r.tache());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        requireExists(id);
        commandGateway.sendAndWait(new DeleteParticipantCommand(id));
    }

    private void requireExists(String id) {
        boolean exists = queryGateway
                .query(new FindParticipantByIdQuery(id), ResponseTypes.optionalInstanceOf(ParticipantResponse.class))
                .join().isPresent();
        if (!exists) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Participant not found: " + id);
        }
    }
}
