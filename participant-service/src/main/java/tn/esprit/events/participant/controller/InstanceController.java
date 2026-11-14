package tn.esprit.events.participant.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/participants")
public class InstanceController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/whoami")
    public Map<String, String> whoami() {
        return Map.of("service", "participant-service", "port", port);
    }
}
