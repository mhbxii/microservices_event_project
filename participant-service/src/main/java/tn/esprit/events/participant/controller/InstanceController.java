package tn.esprit.events.participant.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.net.UnknownHostException;

@RestController
@RequestMapping("/participants")
public class InstanceController {

    public record WhoAmI(String service, String port, String instance) {
    }

    @Value("${server.port}")
    private String port;

    @GetMapping("/whoami")
    public WhoAmI whoami() throws UnknownHostException {
        // in Docker, the hostname is the container id: it differs per replica
        return new WhoAmI("participant-service", port, InetAddress.getLocalHost().getHostName());
    }
}
