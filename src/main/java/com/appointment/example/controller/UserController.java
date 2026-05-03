package com.appointment.example.controller;

import com.appointment.example.dto.UserDTO;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/usuarios")
public class UserController {

    private final UsuarioService usuarioService;

    //armamos el contructor
    public UserController(UsuarioService usuarioService){
        this.usuarioService=usuarioService;
    }

    //armamos los endpoints

    //este es para CREAR EL USUARIO
    @PostMapping("/createUser")
    public User create(@RequestBody UserDTO userdto){
        return usuarioService.createUser;


    }

}
