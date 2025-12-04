package se.mojujo.ee_lektion5_webflux.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import se.mojujo.ee_lektion5_webflux.model.dto.CustomUserCreationDTO;
import se.mojujo.ee_lektion5_webflux.model.mapper.CustomUserMapper;

@Service
public class CustomUserService {

    private final CustomUserRepository customUserRepository;
    private final Logger logger = LoggerFactory.getLogger(CustomUserService.class);
    private final CustomUserMapper customUserMapper;

    @Autowired
    public CustomUserService(CustomUserRepository customUserRepository, CustomUserMapper customUserMapper) {
        this.customUserRepository = customUserRepository;
        this.customUserMapper = customUserMapper;
    }

    public Mono<CustomUser> createCustomUser(CustomUserCreationDTO customUserCreationDTO) {

        logger.info("createCustomUser");
        return customUserRepository.save(customUserMapper.toEntity(customUserCreationDTO));
    }
}
