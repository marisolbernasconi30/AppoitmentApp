package com.appointment.example.service.login;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.appointment.example.entity.login.PasswordResetToken;
import com.appointment.example.entity.login.Usuario;
import com.appointment.example.exception.TokenExpiradoException;
import com.appointment.example.exception.TokenInvalidoException;
import com.appointment.example.repository.login.PasswordResetTokenRepository;
import com.appointment.example.repository.login.UsuarioRepository;

@Service
public class PasswordResetService {

    private final UsuarioRepository userRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final MailService mailService;

    public PasswordResetService(UsuarioRepository userRepository,
            PasswordResetTokenRepository tokenRepository,
            PasswordEncoder passwordEncoder,
            MailService mailService) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.mailService = mailService;
    }

    @Transactional
    public void solicitarReset(String email) {

        Optional<Usuario> userOpt = userRepository.findByEmail(email);

        if (userOpt.isEmpty()) {
            return;
        }

        Usuario user = userOpt.get();

        tokenRepository.deleteByUsuario(user);
        tokenRepository.flush(); // ← esta es la línea nueva

        String token = UUID.randomUUID().toString();

        PasswordResetToken resetToken = new PasswordResetToken(
                token, user, LocalDateTime.now().plusMinutes(30));

        tokenRepository.save(resetToken);

        mailService.enviarEmailReset(user.getEmail(), token);
    }

    @Transactional
    public void resetearPassword(String token, String nuevaPassword) {

        PasswordResetToken resetToken = tokenRepository.findByToken(token)
                .orElseThrow(() -> new TokenInvalidoException("El link no es válido o ya fue usado."));

        if (resetToken.getFechaExpiracion().isBefore(LocalDateTime.now())) {
            tokenRepository.delete(resetToken);
            throw new TokenExpiradoException("El link expiró. Solicitá uno nuevo.");
        }

        Usuario user = resetToken.getUsuario();
        user.setpassword(passwordEncoder.encode(nuevaPassword));
        userRepository.save(user);

        tokenRepository.delete(resetToken);
    }
}