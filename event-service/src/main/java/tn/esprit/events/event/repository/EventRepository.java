package tn.esprit.events.event.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.events.event.entity.Event;

public interface EventRepository extends JpaRepository<Event, String> {
}
