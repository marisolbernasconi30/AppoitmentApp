package com.appointment.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "especialista_appointment")
public class Especialista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long especialistaId;
    private String especialistaName;
    private String especialistalastname;
    private int especialistadni;
    private Long phonenumberEspecialista;
    private boolean isActiveEspecialista = true;

    public Especialista (){
    }

    public Especialista (String especialistaName, String especialistalastname, int especialistadni,  Long phonenumberEspecialista){
        this.especialistaName = especialistaName;
        this.especialistalastname = especialistalastname;
        this.especialistadni = especialistadni;
        this.phonenumberEspecialista = phonenumberEspecialista;
    }


    public long getEspecialistaId() {
        return especialistaId;
    }
    public void setEspecialistaId(long especialistaId) {
        this.especialistaId = especialistaId;
    }

    public String getEspecialistaName() {
        return especialistaName;
    }
    public void setEspecialistaName(String especialistaName) {
        this.especialistaName = especialistaName;
    }

    public String getEspecialistalastname() {
        return especialistalastname;
    }
    public void setEspecialistalastname(String especialistalastname) {
        this.especialistalastname = especialistalastname;
    }
    public int getEspecialistadni() {
        return especialistadni;
    }
    public void setEspecialistadni(int especialistadni) {
        this.especialistadni = especialistadni;
    }
    public Long getPhonenumberEspecialista() {
        return phonenumberEspecialista;
    }
    public void setPhonenumberEspecialista(Long phonenumberEspecialista) {
        this.phonenumberEspecialista = phonenumberEspecialista;
    }
    public boolean isActiveEspecialista() {
        return isActiveEspecialista;
    }
    public void setActiveEspecialista(boolean isActiveEspecialista) {
        this.isActiveEspecialista = isActiveEspecialista;
    }

}
