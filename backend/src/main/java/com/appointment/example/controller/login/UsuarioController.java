package com.appointment.example.controller.login;

import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.appointment.example.dto.login.UsuarioCreateDTO;
import com.appointment.example.dto.login.UsuarioResponseDTO;
import com.appointment.example.dto.login.UsuarioUpdateDTO;
import com.appointment.example.service.login.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<UsuarioResponseDTO> listar() {
        return usuarioService.listar();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public UsuarioResponseDTO obtenerPorId(@PathVariable Long id) {
        return usuarioService.obtenerPorId(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public UsuarioResponseDTO crear(@RequestBody UsuarioCreateDTO dto) {
        return usuarioService.crear(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public UsuarioResponseDTO actualizar(@PathVariable Long id, @RequestBody UsuarioUpdateDTO dto) {
        return usuarioService.actualizar(id, dto);
    }

    @PutMapping("/{id}/baja")
    @PreAuthorize("hasAuthority('ADMIN')")
    public void darDeBaja(@PathVariable Long id) {
        usuarioService.darDeBaja(id);
    }
}