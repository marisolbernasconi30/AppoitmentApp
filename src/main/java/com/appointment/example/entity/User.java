package com.appointment.example.entity;


import jakarta.persistence.*;

//import java.time.LocalDateTime;


@Entity
@Table(name = "user_appointment")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long userId;
    private String nameUser;
    private String lastname;
    private int dni;
   // private String nameSpecialist; //hay que borrar



   // private LocalDateTime appointmentDateTime; //hay que borrar

    /*
    en postman para llamar a la fecha es: 
     "appointmentDateTime": "2026-06-25T15:30:00",
    */
    private Long phonenumber;
    private boolean isActive = true;

    public User (){
    }

    public User (String nameUser, String lastname, int dni, /*String nameSpecialist, LocalDateTime appointmentDateTime,*/ Long phonenumber){
        this.nameUser = nameUser;
        this.lastname = lastname;
        this.dni = dni;
       // this.nameSpecialist = nameSpecialist; //borrar
       // this.appointmentDateTime = appointmentDateTime; //borar
        this.phonenumber = phonenumber;
        //this.isActive = isActive;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

   /*  public String getNameSpecialist() { //borrar
        return nameSpecialist;
    }

    public void setNameSpecialist(String nameSpecialist) { //borrar
        this.nameSpecialist = nameSpecialist;
    }

    public LocalDateTime getCalendario() { //borrar
        return appointmentDateTime;
    }

    public void setCalendario(LocalDateTime appointmentDateTime) { //borrar
        this.appointmentDateTime = appointmentDateTime;
    }*/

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
