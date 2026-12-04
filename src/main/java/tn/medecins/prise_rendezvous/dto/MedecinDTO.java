package tn.medecins.prise_rendezvous.dto;

import java.util.List;

public record MedecinDTO(
        Long id,
        String nomComplet,
        List<String> specialites
) {}