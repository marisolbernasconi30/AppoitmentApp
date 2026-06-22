package com.appointment.example.entity;


import jakarta.persistence.*;


import java.util.Calendar;

@Entity
@Table(name = "user_appointment")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long userId;
    private String nameUser;
    private String lastname;
    private int dni;
    private String nameSpecialist;

@Temporal(TemporalType.TIMESTAMP)

    private Calendar calendario;
    private Long phonenumber;
    private boolean isActive = true;

    public User (){
    }

    public User (String nameUser, String lastname, int dni, String nameSpecialist, Calendar calendario, Long phonenumber){
        this.nameUser = nameUser;
        this.lastname = lastname;
        this.dni = dni;
        this.nameSpecialist = nameSpecialist;
        this.calendario = calendario;
        this.phonenumber = phonenumber;
        //this.isActive = isActive;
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

    public Calendar getCalendario() {
        return calendario;
    }

    public void setCalendario(Calendar calendario) {
        this.calendario = calendario;
    }

    public Long getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(Long phonenumber) {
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
    public void setNameUser(String nameUser){
        this.nameUser = nameUser;
    }
    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }


}
