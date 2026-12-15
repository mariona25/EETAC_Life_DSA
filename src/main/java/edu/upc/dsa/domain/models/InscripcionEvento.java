package edu.upc.dsa.domain.models;

public class InscripcionEvento {

    private int idUser;

    public InscripcionEvento() {
    }

    public InscripcionEvento(int idUser) {
        this.idUser = idUser;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }
}