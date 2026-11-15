package tn.esprit.events.event.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import tn.esprit.events.event.dto.ParticipantClientResponse;

import java.util.List;

@FeignClient(name = "participant-service", url = "${clients.participant.url:}")
public interface ParticipantClient {

    @GetMapping("/participants/{id}")
    ParticipantClientResponse findById(@PathVariable("id") String id);

    @GetMapping("/participants")
    List<ParticipantClientResponse> search(@RequestParam("nom") String nom,
                                           @RequestParam("prenom") String prenom,
                                           @RequestParam("tache") String tache);
}
