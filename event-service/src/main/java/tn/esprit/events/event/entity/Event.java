package tn.esprit.events.event.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private double cout;

    // ids of Participants, who live in participant-service
    @ElementCollection(fetch = FetchType.EAGER)
    @Builder.Default
    private Set<String> participantIds = new HashSet<>();
}
