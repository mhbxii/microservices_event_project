package tn.esprit.events.logistics.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Logistics {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String description;
    private boolean reserve;
    private double prixUnit;
    private int quantite;

    // id of the Event, which lives in event-service (no JPA relation across services)
    private String eventId;
}
