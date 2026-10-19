package com.appointment.example.service.login;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.appointment.example.dto.login.UsuarioCreateDTO;
import com.appointment.example.dto.login.UsuarioResponseDTO;
import com.appointment.example.dto.login.UsuarioUpdateDTO;
import com.appointment.example.repository.login.UsuarioRepository;
import com.appointment.example.entity.login.Usuario;

@Service
public class UsuarioService {

       private final UsuarioRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UsuarioResponseDTO> listar() {
        return userRepository.findAll().stream()
                .map(UsuarioResponseDTO::new)
                .toList();
    }

    public UsuarioResponseDTO obtenerPorId(Long id) {
        Usuario user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return new UsuarioResponseDTO(user);
    }

    public UsuarioResponseDTO crear(UsuarioCreateDTO dto) {

        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new RuntimeException("Ya existe un usuario con ese username");
        }

        Usuario user = Usuario.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .firstname(dto.getFirstname())
                .lastname(dto.getLastname())
                .role(dto.getRole())
                .build();

        return new UsuarioResponseDTO(userRepository.save(user));
    }

    public UsuarioResponseDTO actualizar(Long id, UsuarioUpdateDTO dto) {

        Usuario user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        user.setfirstname(dto.getFirstname());
        user.setlastname(dto.getLastname());
        user.setRole(dto.getRole());

        return new UsuarioResponseDTO(userRepository.save(user));
    }

    public void darDeBaja(Long id) {
        Usuario user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        user.setActivo(false);
        userRepository.save(user);
    }
    
}
