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
    @PostMapping("NuevoEspecialista") //funciona
    public EspecialistaDTO postEspecialista(@RequestBody EspecialistaDTO especialistaDTO) {
        
        return especialistaService.save(especialistaDTO);
    }
    


    //BUSCAMOS UN ESPECIALISTA POR ID

    @GetMapping("EspecialistaId/{especialistaId}")//FUNCIONA
    public Especialista especialistaId(@PathVariable Long especialistaId) {
        return especialistaService.findById(especialistaId);
    }
    

    //BUSCAMOS A TODOS LOS ESPECIALISTAS
    @GetMapping("EspecialistasList") //funciona
    public List<Especialista> listarEspecialistas() {
        return especialistaService.listarEspecialistas();
    }

     //BUSCAMOS A TODOS LOS ESPECIALISTAS SEGUN SU AREA
    @GetMapping("EspecialistasList/{areaEspecialista}") //funciona
    public List<Especialista> especialistasListByArea(@PathVariable String areaEspecialista) {
        return especialistaService.findAllByArea(areaEspecialista);
    }

    //ELIMINAMOS UN ESPECIALISTA POR ID
    @DeleteMapping("path/{especialistaId}") //FUNCIONA
    public Especialista deleteEspecialista(@PathVariable Long especialistaId) {
        return especialistaService.deleteEspecialista(especialistaId);
    }

    //ACTUALIZAMOS UN ESPECIALISTA POR ID
    @PutMapping("path/{especialistaId}") //FUNCIONA
    public Especialista actualizarEspecialista(@PathVariable Long especialistaId, @RequestBody Especialista especialista) { //aca hay un error, el id es Long
        return especialistaService.updateEspecialista(especialistaId, especialista); 
    }
        
    }




