package tn.esprit.events.participant.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/participants")
public class InstanceController {

    public record WhoAmI(String service, String port) {
    }

    @Value("${server.port}")
    private String port;

    @GetMapping("/whoami")
    public WhoAmI whoami() {
        return new WhoAmI("participant-service", port);
    }
}
