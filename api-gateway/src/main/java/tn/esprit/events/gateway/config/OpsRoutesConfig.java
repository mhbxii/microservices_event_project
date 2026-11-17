package tn.esprit.events.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpMethod;

/** Dev-only routes used by the resilience console. Loaded only with the profile "chaos". */
@Configuration
@Profile("chaos")
public class OpsRoutesConfig {

    @Bean
    public RouteLocator opsRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("event-circuitbreakers", r -> r.path("/_ops/event/circuitbreakers")
                        .and().method(HttpMethod.GET)
                        .filters(f -> f.setPath("/actuator/circuitbreakers"))
                        .uri("lb://event-service"))
                .route("logistics-chaos", r -> r.path("/_ops/logistics/chaos/**")
                        .and().method(HttpMethod.POST)
                        .filters(f -> f.rewritePath("/_ops/logistics/chaos/(?<mode>.*)", "/logistics/chaos/${mode}"))
                        .uri("lb://logistics-service"))
                .build();
    }
}
