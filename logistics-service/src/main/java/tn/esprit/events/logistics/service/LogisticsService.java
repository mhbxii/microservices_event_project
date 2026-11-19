package tn.esprit.events.logistics.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.events.logistics.dto.LogisticsRequest;
import tn.esprit.events.logistics.dto.LogisticsResponse;
import tn.esprit.events.logistics.entity.Logistics;
import tn.esprit.events.logistics.repository.LogisticsRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LogisticsService {

    private final LogisticsRepository repository;

    public LogisticsResponse create(LogisticsRequest r) {
        Logistics l = Logistics.builder()
                .description(r.description())
                .reserve(r.reserve())
                .prixUnit(r.prixUnit())
                .quantite(r.quantite())
                .eventId(r.eventId())
                .build();
        return toResponse(repository.save(l));
    }

    public List<LogisticsResponse> find(String eventId, Boolean reserve) {
        List<Logistics> list;
        if (eventId != null && reserve != null) {
            list = repository.findByEventIdAndReserve(eventId, reserve);
        } else if (eventId != null) {
            list = repository.findByEventId(eventId);
        } else if (reserve != null) {
            list = repository.findByReserve(reserve);
        } else {
            list = repository.findAll();
        }
        return list.stream().map(this::toResponse).toList();
    }

    public LogisticsResponse findById(String id) {
        return toResponse(getOrThrow(id));
    }

    public LogisticsResponse update(String id, LogisticsRequest r) {
        Logistics l = getOrThrow(id);
        l.setDescription(r.description());
        l.setReserve(r.reserve());
        l.setPrixUnit(r.prixUnit());
        l.setQuantite(r.quantite());
        l.setEventId(r.eventId());
        return toResponse(repository.save(l));
    }

    public void delete(String id) {
        repository.delete(getOrThrow(id));
    }

    private Logistics getOrThrow(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Logistics not found: " + id));
    }

    private LogisticsResponse toResponse(Logistics l) {
        return new LogisticsResponse(l.getId(), l.getDescription(), l.isReserve(),
                l.getPrixUnit(), l.getQuantite(), l.getEventId());
    }
}
