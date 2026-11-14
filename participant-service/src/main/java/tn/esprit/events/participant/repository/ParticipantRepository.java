package tn.esprit.events.participant.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.events.participant.entity.Participant;

public interface ParticipantRepository extends JpaRepository<Participant, String> {
}
