package tn.esprit.events.event.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.events.event.entity.Event;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, String> {
    List<Event> findByDateDebutBetween(LocalDate from, LocalDate to);
    List<Event> findDistinctByParticipantIdsIn(Collection<String> participantIds);
}
