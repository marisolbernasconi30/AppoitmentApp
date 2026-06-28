package com.appointment.example.dto;

public class EspecialistaDTO {
    
    private Long especialistaId;
    private String especialistaName;
    private String especialistalastname;
    private String areaEspecialista;
    private int especialistadni;
    private Long phonenumberEspecialista;
    private boolean isActiveEspecialista = true;

    public Long getEspecialistaId() {
        return especialistaId;
    }
    public void setEspecialistaId(Long especialistaId) {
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

    public String getAreaEspecialista() {
        return areaEspecialista;
    }
    public void setAreaEspecialista(String areaEspecialista) {
        this.areaEspecialista = areaEspecialista;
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
