package se.mojujo.ee_lektion5_webflux.model;


import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomUserRepository extends R2dbcRepository<CustomUser, Long> {
}
