package se.mojujo.ee_lektion5_webflux.model;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import se.mojujo.ee_lektion5_webflux.model.dto.CustomUserCreationDTO;
import se.mojujo.ee_lektion5_webflux.model.dto.CustomUserResponseDTO;
import se.mojujo.ee_lektion5_webflux.model.mapper.CustomUserMapper;

@RestController
@RequestMapping("/api")
public class CustomUserRestController {

    private final CustomUserService customUserService;
    private final CustomUserMapper customUserMapper;


    @Autowired
    public CustomUserRestController(CustomUserService customUserService, CustomUserMapper customUserMapper) {
        this.customUserService = customUserService;
        this.customUserMapper = customUserMapper;
    }

    @PostMapping("/create")
    public Mono<ResponseEntity<CustomUserResponseDTO>> createCustomUser(@Valid @RequestBody CustomUserCreationDTO dto) {
        return customUserService.createCustomUser(dto)
                .map(savedUser -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(customUserMapper.toResponseDTO(savedUser))
                );
    }
}
