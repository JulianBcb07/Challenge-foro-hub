package com.julianB.forohub;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.julianB.forohub.repositories.UsuarioRepository;

@SpringBootApplication
@RequiredArgsConstructor
public class ForoHubApplication implements CommandLineRunner {

    private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(ForoHubApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

    }
}
