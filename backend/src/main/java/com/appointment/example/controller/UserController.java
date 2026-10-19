package com.appointment.example.controller;

import com.appointment.example.dto.UserDTO;
import com.appointment.example.entity.User;
import org.springframework.web.bind.annotation.*;
import com.appointment.example.service.UserService;
import java.util.List;



@RestController
@RequestMapping("/pacientes")
public class UserController {

    private final UserService userService;

    //armamos el contructor
    public UserController(UserService userService){
        this.userService=userService;
    }

    //armamos los endpoints

    //este es para CREAR EL USUARIO
    @PostMapping("/createUser") //funciona
    public UserDTO create(@RequestBody UserDTO userDTO){
        return userService.createUser(userDTO);
    }

    @GetMapping ("/CitasList") //me lista TODOS los clientes
    public List<User> listarCitas(){ //funciona
     return userService.listar();
    }

    @GetMapping("/{id}") //ME TRAE clientes POR ID 
    public User getCitaById(@PathVariable Long id) { //funciona
        return userService.getCitaById(id);
    }

    // 5) puedo eliminar de la faz de la tierra ese cliente //METODO DELETE 

    @DeleteMapping("/eliminar/{id}") //funciona
    public void deleteCita(@PathVariable Long id) {
       userService.deleteCita(id);
    
    }

    //puedo editar el contenido de  ese cliente // METODO PUT   @PutMapping("/modificar/{id}")

    @PutMapping("/modificar/{id}") //funciona
    public User updateCita(@PathVariable Long id, @RequestBody User user){
        return userService.update(id, user);
    }

}
