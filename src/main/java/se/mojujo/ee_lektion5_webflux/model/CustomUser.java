package se.mojujo.ee_lektion5_webflux.model;


import org.springframework.data.relational.core.mapping.Table;

@Table(name = "users")
public record CustomUser(
        Long id,
        String username,
        String password
) {}
