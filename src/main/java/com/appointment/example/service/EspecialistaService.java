package com.appointment.example.service;

import com.appointment.example.dto.EspecialistaDTO;
import com.appointment.example.repository.EspecialistaRepository;
import com.appointment.example.entity.Especialista;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EspecialistaService {

    private final EspecialistaRepository especialistaRepository;

    public EspecialistaService(EspecialistaRepository especialistaRepository) {
        this.especialistaRepository = especialistaRepository;
    }

    public EspecialistaDTO save(EspecialistaDTO especialistaDTO) {
        Especialista especialista = new Especialista();
        especialista.setEspecialistaId(especialistaDTO.getEspecialistaId());
        especialista.setEspecialistaName(especialistaDTO.getEspecialistaName());
        especialista.setEspecialistalastname(especialistaDTO.getEspecialistalastname());
        especialista.setEspecialistadni(especialistaDTO.getEspecialistadni());
        especialista.setPhonenumberEspecialista(especialistaDTO.getPhonenumberEspecialista());
        especialista.setActiveEspecialista(especialistaDTO.isActiveEspecialista());

        Especialista savedEspecialista = especialistaRepository.save(especialista);

        EspecialistaDTO savedEspecialistaDTO = new EspecialistaDTO();
        savedEspecialistaDTO.setEspecialistaId(savedEspecialista.getEspecialistaId());
        savedEspecialistaDTO.setEspecialistaName(savedEspecialista.getEspecialistaName());
        savedEspecialistaDTO.setEspecialistalastname(savedEspecialista.getEspecialistalastname());
        savedEspecialistaDTO.setEspecialistadni(savedEspecialista.getEspecialistadni());
        savedEspecialistaDTO.setPhonenumberEspecialista(savedEspecialista.getPhonenumberEspecialista());
        savedEspecialistaDTO.setActiveEspecialista(savedEspecialista.isActiveEspecialista());

        return savedEspecialistaDTO;
    }
    

  //GET (Obtener) Repository → Entity → DTO → Cliente 
public Especialista getEspecialistaId(Long especialistaId) { 
       return especialistaRepository.findById(especialistaId).orElseThrow(() -> new RuntimeException("Especialista no encontrado"));
    }

 //GET ALL (Listar) Repository → Lista<Entity> → Lista<DTO> → Cliente

public List<Especialista> listarEspecialistas() { 
       return especialistaRepository.findAll(); 
    }


//PUT (Actualizar) Cliente → DTO → Service → Entity existente → Repository

public Especialista update(Long especialistaId, EspecialistaDTO dto){

    Especialista especialista = especialistaRepository.findById(especialistaId)
            .orElseThrow();

    especialista.setEspecialistaId(dto.getEspecialistaId());
    especialista.setEspecialistaName(dto.getEspecialistaName());
    especialista.setEspecialistalastname(dto.getEspecialistalastname());
    especialista.setEspecialistadni(dto.getEspecialistadni());
    especialista.setPhonenumberEspecialista(dto.getPhonenumberEspecialista());
    especialista.setActiveEspecialista(dto.isActiveEspecialista());
    return especialistaRepository.save(especialista);
    
}


//DELETE Generalmente no necesitás DTO.

public void delete(Long especialistaId){
    especialistaRepository.deleteById(especialistaId);
}

public List<Especialista> findAll() { // @GetMapping("EspecialistasList")
   return especialistaRepository.findAll();
}

public Especialista deleteEspecialista(String especialistaId) {

    Especialista especialista = especialistaRepository.findById(Long.parseLong(especialistaId))
            .orElseThrow(() -> new RuntimeException("Especialista no encontrado"));
            especialista.setActiveEspecialista(false);
        return especialistaRepository.save(especialista);
        

}

public Especialista updateEspecialista(String especialistaId, Especialista especialista) {

    Especialista especialistaActualizado = especialistaRepository.findById(Long.parseLong(especialistaId))
            .orElseThrow(() -> new RuntimeException("Especialista no encontrado"));


    especialistaActualizado.setEspecialistaId(especialista.getEspecialistaId());
    especialistaActualizado.setEspecialistaName(especialista.getEspecialistaName());
    especialistaActualizado.setEspecialistalastname(especialista.getEspecialistalastname());
    especialistaActualizado.setEspecialistadni(especialista.getEspecialistadni());
    especialistaActualizado.setPhonenumberEspecialista(especialista.getPhonenumberEspecialista());
    especialistaActualizado.setActiveEspecialista(especialista.isActiveEspecialista());

    return especialistaRepository.save(especialistaActualizado);
    

}

public List<Especialista> findAllByArea(String areaEspecialista) {
   return especialistaRepository.findByAreaEspecialista(areaEspecialista);
}



}
