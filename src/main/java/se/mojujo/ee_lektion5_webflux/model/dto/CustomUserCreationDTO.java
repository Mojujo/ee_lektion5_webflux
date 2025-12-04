package se.mojujo.ee_lektion5_webflux.model.dto;

import jakarta.validation.constraints.NotBlank;

public record CustomUserCreationDTO(

        @NotBlank
        String username,
        String password
) {
}
