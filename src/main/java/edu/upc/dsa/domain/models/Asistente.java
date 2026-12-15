package edu.upc.dsa.domain.models;

public class Asistente {
    private int idUser;
    private String nombre;
    private String apellidos;
    private String avatarUrl;

    public Asistente() {}

    public Asistente(int idUser, String nombre, String apellidos, String avatarUrl) {
        this.idUser = idUser;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.avatarUrl = avatarUrl;
    }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
}