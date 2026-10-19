package com.appointment.example.config.login;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.appointment.example.entity.enums.login.Role;
import com.appointment.example.entity.login.Usuario;
import com.appointment.example.repository.login.UsuarioRepository;

@Component
public class AdminInicialRunner implements CommandLineRunner {

    private final UsuarioRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminInicialRunner(UsuarioRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        boolean existeAdmin = userRepository.findAll().stream()
                .anyMatch(u -> u.getRole() == Role.ADMIN);

        if (!existeAdmin) {
            Usuario admin = Usuario.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("cambiar123"))
                    .firstname("Administrador")
                    .lastname("Sistema")
                    .role(Role.ADMIN)
                    .build();
            userRepository.save(admin);
            System.out.println("Usuario ADMIN inicial creado: admin / cambiar123");
        }
    }
}