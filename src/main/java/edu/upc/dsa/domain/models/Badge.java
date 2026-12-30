package edu.upc.dsa.domain.models;

public class Badge {
    private int id; //afegit post mínim 2 x implementarho a base de dades
    private String code; //afegit post mínim 2
    private String name;
    private String avatar;
    private String description; //afegit post mínim 2

    public Badge() {}

    public Badge(int id, String code, String name, String avatar, String description) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.avatar = avatar;
        this.description = description;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}