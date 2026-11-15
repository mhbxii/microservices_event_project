package tn.esprit.events.event.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import tn.esprit.events.event.dto.LogisticsClientRequest;
import tn.esprit.events.event.dto.LogisticsClientResponse;

import java.util.List;

@FeignClient(name = "logistics-service", url = "${clients.logistics.url:}")
public interface LogisticsClient {

    @PostMapping("/logistics")
    LogisticsClientResponse create(@RequestBody LogisticsClientRequest request);

    @GetMapping("/logistics")
    List<LogisticsClientResponse> find(@RequestParam("eventId") String eventId,
                                       @RequestParam("reserve") Boolean reserve);
}
