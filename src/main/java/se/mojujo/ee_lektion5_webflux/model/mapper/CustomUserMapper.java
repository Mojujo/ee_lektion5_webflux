package se.mojujo.ee_lektion5_webflux.model.mapper;

import org.springframework.stereotype.Component;
import se.mojujo.ee_lektion5_webflux.model.CustomUser;
import se.mojujo.ee_lektion5_webflux.model.dto.CustomUserCreationDTO;
import se.mojujo.ee_lektion5_webflux.model.dto.CustomUserResponseDTO;

@Component
public class CustomUserMapper {

    public CustomUser toEntity(CustomUserCreationDTO dto) {
        return new CustomUser(
                null,
                dto.username(),
                dto.password()
        );
    }

    public CustomUserResponseDTO toResponseDTO(CustomUser customUser) {
        return new CustomUserResponseDTO(
                customUser.id(),
                customUser.username()
        );
    }
}
