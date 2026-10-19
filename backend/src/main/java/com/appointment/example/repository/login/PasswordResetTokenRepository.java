package com.appointment.example.repository.login;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.appointment.example.entity.login.PasswordResetToken;
import com.appointment.example.entity.login.Usuario;


public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {
    Optional<PasswordResetToken> findByToken(String token);
    void deleteByUsuario(Usuario usuario);
}