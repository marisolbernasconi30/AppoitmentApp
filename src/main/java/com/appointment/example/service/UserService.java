package com.appointment.example.service;

import com.appointment.example.dto.UserDTO;
import com.appointment.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.appointment.example.entity.User;


@Service
public class UserService {

    private final UserRepository userRepository;


    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserDTO createUser(UserDTO dto){

        User user = new User();
        
        user.setNameUser(dto.getNameUser());
        user.setLastname(dto.getLastname());
        user.setDni(dto.getDni());
        user.setNameSpecialist(dto.getNameSpecialist());
        user.setDate(dto.getDate());
        user.setPhonenumber(dto.getPhonenumber());
        user.setActive(dto.isActive());

        User saved = userRepository.save(user);

        UserDTO response = new UserDTO();

        response.setUserId(saved.getUserId());
        response.setNameUser(saved.getNameUser());
        response.setLastname(saved.getLastname());
        response.setDni(saved.getDni());
        response.setNameSpecialist(saved.getNameSpecialist());
        response.setDate(saved.getDate());
        response.setPhonenumber(saved.getPhonenumber());
        response.setActive(saved.isActive());
        return response;
    }


}
