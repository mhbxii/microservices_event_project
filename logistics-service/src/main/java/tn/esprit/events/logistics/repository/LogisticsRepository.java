package tn.esprit.events.logistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.events.logistics.entity.Logistics;

import java.util.List;

public interface LogisticsRepository extends JpaRepository<Logistics, String> {
    List<Logistics> findByEventId(String eventId);
    List<Logistics> findByReserve(boolean reserve);
    List<Logistics> findByEventIdAndReserve(String eventId, boolean reserve);
}
