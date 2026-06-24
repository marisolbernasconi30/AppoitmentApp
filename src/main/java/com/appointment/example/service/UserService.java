package com.appointment.example.service;

import com.appointment.example.dto.UserDTO;
import com.appointment.example.repository.UserRepository;

import java.util.List;

import org.springframework.stereotype.Service;
import com.appointment.example.entity.User;


@Service
public class UserService {

    private final UserRepository userRepository;


    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserDTO createUser(UserDTO dto){ //este es para CREAR EL USUARIO  @PostMapping("/createUser")
        //recibe un dto y lo tiene que transformar en entity para guardarlo en la base de datos
        User user = new User(); //creamos una nueva instancia de User
        user.setNameUser(dto.getNameUser()); //seteamos el nombre del usuario con el valor del dto
       user.setLastname(dto.getLastname());
        user.setDni(dto.getDni());
        user.setNameSpecialist(dto.getNameSpecialist());
        user.setCalendario(dto.getCalendario());
        user.setPhonenumber(dto.getPhonenumber());
        user.setActive(dto.isActive());

        User savedUser = userRepository.save(user); //guardamos el usuario en la base de datos y obtenemos el usuario guardado con su id generado

        //ahora tenemos que transformar el usuario guardado en un dto para devolverlo al controlador
        UserDTO savedUserDTO = new UserDTO();
        savedUserDTO.setUserId(savedUser.getUserId());
        savedUserDTO.setNameUser(savedUser.getNameUser());
        savedUserDTO.setLastname(savedUser.getLastname());
        savedUserDTO.setDni(savedUser.getDni());
        savedUserDTO.setNameSpecialist(savedUser.getNameSpecialist());
        savedUserDTO.setCalendario(savedUser.getCalendario());
        savedUserDTO.setPhonenumber(savedUser.getPhonenumber());
        savedUserDTO.setActive(savedUser.isActive());
        return savedUserDTO; //devolvemos el dto del usuario guardado
    }

    public List<User> listar() { //@GetMapping ("/CitasList") //me lista TODAS LAS CITAS ¿TODAS ? O SEA, ACTIVAS E INACTIVAS
       return userRepository.findAll(); //Metodo get, lista TODAS las tareas
    }

    public User getCitaById(Long id) { //@GetMapping("/{id}") //ME TRAE LA TAREA POR ID 
       return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User no encontrado"));
    }

    public void deleteCita(Long id) {  // 5) puedo eliminar de la faz de la tierra esa CITA //METODO DELETE @DeleteMapping("/eliminar/{id}")

        userRepository.deleteById(id);
    }

    public User doneCita(Long id) { //@PutMapping("/{id}/done") //ESTE ES EL METODO PARA COMPLETAR LA CITA, O SEA, PASARLA DE TRUE A FALSE

         User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cita no encontrada"));

             user.setActive(false);

        return userRepository.save(user);
    }

   public User update(Long id, User user) { //puedo editar el contenido de  esa cita // METODO PUT   @PutMapping("/modificar/{id}")

    User citaActualizada = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cita no encontrada"));

    citaActualizada.setNameUser(user.getNameUser());
    citaActualizada.setLastname(user.getLastname());
    citaActualizada.setDni(user.getDni());
    citaActualizada.setNameSpecialist(user.getNameSpecialist());
    citaActualizada.setCalendario(user.getCalendario());
    citaActualizada.setPhonenumber(user.getPhonenumber());
    citaActualizada.setActive(user.isActive());

    return userRepository.save(citaActualizada);
}


}
