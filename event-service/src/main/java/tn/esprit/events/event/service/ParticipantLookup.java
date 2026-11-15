package tn.esprit.events.event.service;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tn.esprit.events.event.client.ParticipantClient;
import tn.esprit.events.event.dto.ParticipantClientResponse;
import tn.esprit.events.event.resilience.FallbackErrors;

import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class ParticipantLookup {

    private final ParticipantClient client;

    @Retry(name = "participantService", fallbackMethod = "fallback")
    @CircuitBreaker(name = "participantService")
    @RateLimiter(name = "participantService")
    public Optional<ParticipantClientResponse> findById(String id) {
        log.info("Calling participant-service for id {}", id);
        try {
            ParticipantClientResponse response = client.findById(id);
            if (response == null || response.id() == null) {
                throw new IllegalStateException("Invalid response from participant-service");
            }
            return Optional.of(response);
        } catch (FeignException.NotFound e) {
            return Optional.empty();   // business answer, not a failure
        }
    }

    public Optional<ParticipantClientResponse> fallback(String id, Throwable t) {
        log.warn("Fallback for participant {}: {}", id, t.toString());
        throw FallbackErrors.from("participant-service", "participant not verified", t);
    }
}
