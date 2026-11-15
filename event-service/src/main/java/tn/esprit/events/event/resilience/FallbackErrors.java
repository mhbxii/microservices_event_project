package tn.esprit.events.event.resilience;

import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public final class FallbackErrors {

    private FallbackErrors() {
    }

    // Turns the reason a call failed into a clean HTTP error for the client
    public static ResponseStatusException from(String service, String detail, Throwable t) {
        if (t instanceof RequestNotPermitted) {
            return new ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS,
                    "Rate limit exceeded (5 requests/second), retry shortly");
        }
        if (t instanceof CallNotPermittedException) {
            return new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    service + " circuit is OPEN, retry later");
        }
        return new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                service + " unavailable, " + detail);
    }
}
