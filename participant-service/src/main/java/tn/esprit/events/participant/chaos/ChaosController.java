package tn.esprit.events.participant.chaos;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/participants/chaos")
@RequiredArgsConstructor
@org.springframework.context.annotation.Profile("chaos")
public class ChaosController {

    private final ChaosFilter filter;

    @PostMapping("/{mode}")
    public Map<String, String> set(@PathVariable ChaosFilter.Mode mode) {
        filter.setMode(mode);
        return Map.of("chaos", mode.name());
    }
}
