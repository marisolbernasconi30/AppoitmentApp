package com.appointment.example.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Entity
@Table("/appointment")
public class User {

    @Id
    @GeneratedValue

    private Long userId;
    private String nameUser;
    private String lastname;
    private int dni;
    private String nameSpecialist;
    private Date date;
    private int phonenumber;
    private boolean isActive;

    public class User (){
    }

    public class User (String nameUser, String lastname, int dni, String nameSpecialist, int phonenumber, boolean isActive){
        this.nameUser = nameUser;
        this.lastname = lastname;
        this.dni = dni;
        this.nameSpecialist = nameSpecialist;
        this.date = date;
        this.phonenumber = phonenumber;
        this.isActive = isActive;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getNameSpecialist() {
        return nameSpecialist;
    }

    public void setNameSpecialist(String nameSpecialist) {
        this.nameSpecialist = nameSpecialist;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(int phonenumber) {
        this.phonenumber = phonenumber;
    }
    public boolean isActive() {
        return isActive;
    }
    public void setActive(boolean active) {
        isActive = active;
    }
    public Long getUserId(){
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public String getNameUser(){
        return nameUser;
    }
    public void setNameUser(){
        this.nameUser = nameUser;
    }
    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }


}
