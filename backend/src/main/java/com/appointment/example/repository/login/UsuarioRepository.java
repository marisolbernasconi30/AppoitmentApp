package com.appointment.example.repository.login;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.appointment.example.entity.login.Usuario;



public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
     public Optional<Usuario> findByUsername (String username);

    Optional<Usuario> findByEmail(String email); 

}