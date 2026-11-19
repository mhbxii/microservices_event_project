package tn.esprit.events.event.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tn.esprit.events.event.client.LogisticsClient;
import tn.esprit.events.event.dto.LogisticsClientRequest;
import tn.esprit.events.event.dto.LogisticsClientResponse;
import tn.esprit.events.event.resilience.FallbackErrors;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class LogisticsLookup {

    private final LogisticsClient client;

    // GET is safe to repeat, so Retry is allowed
    @Retry(name = "logisticsService", fallbackMethod = "findFallback")
    @CircuitBreaker(name = "logisticsService")
    @RateLimiter(name = "logisticsService")
    public List<LogisticsClientResponse> find(String eventId, Boolean reserve) {
        log.info("Calling logistics-service (find) for event {}", eventId);
        List<LogisticsClientResponse> list = client.find(eventId, reserve);
        if (list == null || list.stream().anyMatch(l -> l == null || l.id() == null)) {
            throw new IllegalStateException("Invalid response from logistics-service");
        }
        return list;
    }

    // POST is NOT safe to repeat (a retry could create duplicates): no @Retry here
    @CircuitBreaker(name = "logisticsService", fallbackMethod = "createFallback")
    @RateLimiter(name = "logisticsService")
    public LogisticsClientResponse create(LogisticsClientRequest request) {
        log.info("Calling logistics-service (create) for event {}", request.eventId());
        LogisticsClientResponse response = client.create(request);
        if (response == null || response.id() == null) {
            throw new IllegalStateException("Invalid response from logistics-service");
        }
        return response;
    }

    @SuppressWarnings("java:S1172") // required by Resilience4j: fallback signature = original params + Throwable
    public List<LogisticsClientResponse> findFallback(String eventId, Boolean reserve, Throwable t) {
        log.warn("Fallback (find) for event {}: {}", eventId, t.toString());
        throw FallbackErrors.from("logistics-service", "logistics not retrieved", t);
    }

    public LogisticsClientResponse createFallback(LogisticsClientRequest request, Throwable t) {
        log.warn("Fallback (create) for event {}: {}", request.eventId(), t.toString());
        throw FallbackErrors.from("logistics-service", "logistics not created", t);
    }
}
