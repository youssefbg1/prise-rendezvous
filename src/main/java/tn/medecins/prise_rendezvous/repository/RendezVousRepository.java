package tn.medecins.prise_rendezvous.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.medecins.prise_rendezvous.entity.RendezVous;

public interface RendezVousRepository
        extends JpaRepository<RendezVous, Long> {
            boolean existsByCreneauId(Long creneauId);
}