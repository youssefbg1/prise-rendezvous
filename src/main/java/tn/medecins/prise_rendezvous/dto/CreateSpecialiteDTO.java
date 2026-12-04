package tn.medecins.prise_rendezvous.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateSpecialiteDTO(
        @NotBlank
        @Size(max = 100)
        String nom,
        @Size(max = 255)
        String description
) {}