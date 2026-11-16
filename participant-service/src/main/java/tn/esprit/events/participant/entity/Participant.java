package tn.esprit.events.participant.entity;

import jakarta.persistence.*;
import lombok.*;

/** READ MODEL: filled only by the projector, never written directly by REST. */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Participant {

    @Id
    private String id;

    private String nom;
    private String prenom;

    @Enumerated(EnumType.STRING)
    private Tache tache;
}
