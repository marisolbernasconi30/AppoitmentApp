package com.appointment.example.dto.login;

import com.appointment.example.entity.enums.login.Role;
import com.appointment.example.entity.login.Usuario;

public class UsuarioResponseDTO {
     private Long id;
    private String username;
    private String firstname;
    private String lastname;
    private Role role;
    private boolean activo;

    public UsuarioResponseDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.username = usuario.getUsername();
        this.firstname = usuario.getfirstname();
        this.lastname = usuario.getlastname();
        this.role = usuario.getRole();
        this.activo = usuario.isActivo();
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public Role getRole() {
        return role;
    }

    public boolean isActivo() {
        return activo;
    }
}
