package com.appointment.example.controller;

import com.appointment.example.dto.UserDTO;
import com.appointment.example.entity.User;
import org.springframework.web.bind.annotation.*;
import com.appointment.example.service.UserService;
import java.util.List;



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

//ESTO YA ES NUEVO 

 @GetMapping ("/CitasList") //me lista TODAS LAS CITAS ¿TODAS ? O SEA, ACTIVAS E INACTIVAS
 public List<User> listarCitas(){
     return userService.listar();
 }

 // CITAS PENDIENTES 

@GetMapping("/baja")
    public List<User> listarCitaBaja(){
        return userService.listar();
    }

// Devuelve la lista de tareas NO COMPLETADAS, TAREAS ACTIVAS, TAREAS PENDIENTES A HACER
    @GetMapping("/alta")
    public List<User> listarCitaHecha(){
        return userService.listar();
    }

    @GetMapping("/{id}") //ME TRAE LA TAREA POR ID 
    public User getCitaById(@PathVariable Long id) {
        return userService.getCitaById(id);
    }


 // 5) puedo eliminar de la faz de la tierra esa CITA //METODO DELETE 

    @DeleteMapping("/eliminar/{id}")
    public void deleteCita(@PathVariable Long id) {
       userService.deleteCita(id);
    
    }


    @PutMapping("/{id}/done") //ESTE ES EL METODO PARA COMPLETAR LA CITA, O SEA, PASARLA DE TRUE A FALSE
    public User doneCita(@PathVariable Long id){
        return userService.doneCita(id);
    }


    //puedo editar el contenido de  esa cita // METODO PUT   @PutMapping("/modificar/{id}")

    @PutMapping("/modificar/{id}")
    public User updateCita(@PathVariable Long id, @RequestBody User user){
        return userService.update(id, user);
    }

}
