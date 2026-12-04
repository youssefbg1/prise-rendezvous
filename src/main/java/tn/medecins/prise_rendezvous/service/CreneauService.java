package tn.medecins.prise_rendezvous.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import tn.medecins.prise_rendezvous.entity.Creneau;
import tn.medecins.prise_rendezvous.entity.Medecin;
import tn.medecins.prise_rendezvous.repository.CreneauRepository;
import tn.medecins.prise_rendezvous.repository.MedecinRepository;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class CreneauService {
    private final CreneauRepository creneauRepository;
    private final MedecinRepository medecinRepository;
    public CreneauService(
            CreneauRepository creneauRepository,
            MedecinRepository medecinRepository) {
        this.creneauRepository = creneauRepository;
        this.medecinRepository = medecinRepository;
    }
    @Transactional
    public Creneau addCreneauToMedecin(
            Medecin medecin,
            LocalDate date,
            LocalTime heureDebut,
            LocalTime heureFin) {
        if (medecin == null || medecin.getId() == null) {
            throw new IllegalArgumentException(
                    "Le médecin est obligatoire."
            );
        }
        if (date == null || heureDebut == null
                || heureFin == null) {
            throw new IllegalArgumentException(
                    "La date et les horaires sont obligatoires."
            );
        }
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "La date ne peut pas être passée."
            );
        }
        if (!heureFin.isAfter(heureDebut)) {
            throw new IllegalArgumentException(
                    "L'heure de fin doit être après l'heure de début."
            );
        }
        Medecin medecinExistant = medecinRepository
                .findById(medecin.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Médecin introuvable."
                        )
                );
        Creneau creneau = new Creneau(date, heureDebut, heureFin, medecinExistant);
        return creneauRepository.save(creneau);
    }
}