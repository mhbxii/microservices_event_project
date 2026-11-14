package tn.esprit.events.participant.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.events.participant.entity.Participant;
import tn.esprit.events.participant.entity.Tache;

import java.util.List;

public interface ParticipantRepository extends JpaRepository<Participant, String> {

    @Query("select p from Participant p where (:nom is null or p.nom = :nom) "
            + "and (:prenom is null or p.prenom = :prenom) "
            + "and (:tache is null or p.tache = :tache)")
    List<Participant> search(@Param("nom") String nom,
                             @Param("prenom") String prenom,
                             @Param("tache") Tache tache);
}
