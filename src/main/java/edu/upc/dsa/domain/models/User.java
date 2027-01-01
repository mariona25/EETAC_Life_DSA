package edu.upc.dsa.domain.models;

import java.util.ArrayList;
import java.util.List;

public class User {
    private int idUser;
    private String username;
    private String email;
    private String password;
    private int ects;
    private int energy;
    private int coins;
    private boolean isGraduated;
    private String graduationDate;
    private List<String> passedMinigames;

    public User() {
        this.ects = 0;
        this.energy = 100;
        this.coins = 20;
        this.isGraduated = false;
        this.passedMinigames = new ArrayList<>();
    }

    public User(String username, String email, String password) {
        this();
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public int getEcts() { return ects; }
    public void setEcts(int ects) { this.ects = ects; }

    public int getEnergy() { return energy; }
    public void setEnergy(int energy) { this.energy = energy; }

    public int getCoins() { return coins; }
    public void setCoins(int coins) { this.coins = coins; }

    public boolean isGraduated() { return isGraduated; }
    public void setGraduated(boolean graduated) { isGraduated = graduated; }

    public List<String> getPassedMinigames() { return passedMinigames; }
    public void setPassedMinigames(List<String> passedMinigames) { this.passedMinigames = passedMinigames; }

    public String getGraduationDate() { return graduationDate; }
    public void setGraduationDate(String graduationDate) { this.graduationDate = graduationDate; }

    @Override
    public String toString() {
        return "User [idUser=" + idUser + ", username=" + username + ", email=" + email + ", ects=" + ects + ", energy=" + energy + ", coins=" + coins + "]";
    }

    public User copyWithoutPassword() {
        User copy = new User();
        copy.setIdUser(this.idUser);
        copy.setUsername(this.username);
        copy.setEmail(this.email);
        copy.setPassword(null);
        copy.setEcts(this.ects);
        copy.setEnergy(this.energy);
        copy.setCoins(this.coins);
        copy.setGraduated(this.isGraduated);
        copy.setGraduationDate(this.graduationDate);
        copy.setPassedMinigames(this.passedMinigames != null
                ? new ArrayList<>(this.passedMinigames)
                : new ArrayList<>());
        return copy;
    }


}