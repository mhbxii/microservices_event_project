package tn.esprit.events.participant.chaos;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

// DEV ONLY: simulates failures on GET /participants/{uuid}. Removed before the final version.
@Component
@org.springframework.context.annotation.Profile("chaos")
public class ChaosFilter extends OncePerRequestFilter {

    public enum Mode { NONE, SLOW, ERROR, CORRUPT }

    private volatile Mode mode = Mode.NONE;

    public void setMode(Mode mode) {
        this.mode = mode;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !("GET".equals(request.getMethod())
                && request.getRequestURI().matches("/participants/[0-9a-fA-F-]{36}"));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        switch (mode) {
            case SLOW -> {
                try {
                    Thread.sleep(6000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                chain.doFilter(req, res);
            }
            case ERROR -> res.setStatus(500);
            case CORRUPT -> {
                res.setStatus(200);
                res.setContentType("application/json");
                res.getWriter().write("{\"unexpected\":\"garbage\"}");
            }
            default -> chain.doFilter(req, res);
        }
    }
}
