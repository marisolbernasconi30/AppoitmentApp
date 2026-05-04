package com.appointment.example.controller;

import com.appointment.example.dto.UserDTO;
import com.appointment.example.entity.User;
import org.springframework.web.bind.annotation.*;
import com.appointment.example.service.UserService;


@RestController
@RequestMapping("/usuarios")
public class UserController {

    private final UserService userService;

    //armamos el contructor
    public UserController(UserService userService){
        this.userService=userService;
    }

    //armamos los endpoints

    //este es para CREAR EL USUARIO
    @PostMapping("/createUser")
    public UserDTO create(@RequestBody UserDTO userDTO){
        return userService.createUser(userDTO);
    }



}
