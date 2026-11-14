package tn.esprit.events.logistics.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.events.logistics.dto.LogisticsRequest;
import tn.esprit.events.logistics.dto.LogisticsResponse;
import tn.esprit.events.logistics.service.LogisticsService;

import java.util.List;

@RestController
@RequestMapping("/logistics")
@RequiredArgsConstructor
public class LogisticsController {

    private final LogisticsService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LogisticsResponse create(@Valid @RequestBody LogisticsRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<LogisticsResponse> find(@RequestParam(required = false) String eventId,
                                        @RequestParam(required = false) Boolean reserve) {
        return service.find(eventId, reserve);
    }

    @GetMapping("/{id}")
    public LogisticsResponse findById(@PathVariable String id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public LogisticsResponse update(@PathVariable String id,
                                    @Valid @RequestBody LogisticsRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
