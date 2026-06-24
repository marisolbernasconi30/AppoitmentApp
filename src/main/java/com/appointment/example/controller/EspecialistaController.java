package com.appointment.example.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.appointment.example.service.EspecialistaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import com.appointment.example.entity.Especialista;
import com.appointment.example.dto.EspecialistaDTO;
import java.util.List;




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
    @GetMapping("EspecialistasList")
    public List<Especialista> especialistasList() {
        return especialistaService.findAll();
    }

     //BUSCAMOS A TODOS LOS ESPECIALISTAS SEGUN SU AREA
    @GetMapping("EspecialistasList/{areaEspecialista}")
    public List<Especialista> especialistasListByArea(@PathVariable String areaEspecialista) {
        return especialistaService.findAllByArea(areaEspecialista);
    }

    //ELIMINAMOS UN ESPECIALISTA POR ID
    @DeleteMapping("path/{especialistaId}")
    public Especialista deleteEspecialista(@PathVariable String especialistaId) {
        return especialistaService.deleteEspecialista(especialistaId);
    }

    //ACTUALIZAMOS UN ESPECIALISTA POR ID
    @PutMapping("path/{especialistaId}")
    public Especialista actualizarEspecialista(@PathVariable String especialistaId, @RequestBody Especialista especialista) {
        return especialistaService.updateEspecialista(especialistaId, especialista); 
    }
        
    }




