package tn.medecins.prise_rendezvous.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import tn.medecins.prise_rendezvous.entity.*;
import tn.medecins.prise_rendezvous.repository.CreneauRepository;
import tn.medecins.prise_rendezvous.repository.MedecinRepository;
import tn.medecins.prise_rendezvous.repository.RendezVousRepository;

import java.time.LocalDateTime;

@Service
public class RendezVousService {
    private final MedecinRepository medecinRepository;
    private final CreneauRepository creneauRepository;
    private final RendezVousRepository rendezVousRepository;
    public RendezVousService(
            MedecinRepository medecinRepository,
            CreneauRepository creneauRepository,
            RendezVousRepository rendezVousRepository) {
        this.medecinRepository = medecinRepository;
        this.creneauRepository = creneauRepository;
        this.rendezVousRepository = rendezVousRepository;
    }
    @Transactional
    public RendezVous addRendezVous(
            Long medecinId, Long creneauId) {
        if (medecinId == null || creneauId == null) {
            throw new IllegalArgumentException(
                    "Les identifiants sont obligatoires."
            );
        }
// 1. Rechercher le médecin
        Medecin medecin = medecinRepository
                .findById(medecinId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Médecin introuvable."
                        )
                );
// 2. Rechercher le créneau
        Creneau creneau = creneauRepository
                .findById(creneauId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Créneau introuvable."
                        )
                );
// 3. Vérifier l'association médecin-créneau
        if (!creneau.getMedecin().getId()
                .equals(medecin.getId())) {
            throw new IllegalArgumentException(
                    "Ce créneau n'appartient pas au médecin."
            );
        }
// 4. Vérifier la disponibilité
        if (creneau.getStatut() != StatutCreneau.DISPONIBLE) {
            throw new IllegalStateException(
                    "Ce créneau n'est pas disponible."
            );
        }
// 5. Réserver le créneau
        creneau.setStatut(StatutCreneau.RESERVE);
// 6. Créer le rendez-vous
        RendezVous rdv = new RendezVous(
                LocalDateTime.now(),
                StatutRendezVous.PLANIFIE,
                creneau
        );
// 7. Enregistrer le rendez-vous
        return rendezVousRepository.save(rdv);
    }
}