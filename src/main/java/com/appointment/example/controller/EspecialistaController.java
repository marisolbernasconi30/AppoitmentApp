package com.appointment.example.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.appointment.example.dto.UserDTO;
import com.appointment.example.service.EspecialistaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import com.appointment.example.dto.EspecialistaDTO;




@RestController
@RequestMapping("/especialistas")
public class EspecialistaController {
    
    private final EspecialistaService especialistaService;

    public EspecialistaController(EspecialistaService especialistaService) {
        this.especialistaService = especialistaService;
    }

    //CREAMOS UN NUEVO ESPECIALISTA
    @PostMapping("NuevoEspecialista") 
    public EspecialistaDTO postEspecialista(@RequestBody EspecialistaDTO especialistaDTO) {
        
        return especialistaService.save(especialistaDTO);
    }
    


    //BUSCAMOS UN ESPECIALISTA POR ID

    @GetMapping("EspecialistaId")
    public String especialistaId(@PathVariable Long especialistaId) {
        return new String();
    }
    

    //BUSCAMOS A TODOS LOS ESPECIALISTAS


    //ELIMINAMOS UN ESPECIALISTA POR ID


    //ACTUALIZAMOS UN ESPECIALISTA POR ID


}
