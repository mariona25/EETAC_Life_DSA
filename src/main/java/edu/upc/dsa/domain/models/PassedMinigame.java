package edu.upc.dsa.domain.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PassedMinigame {
    private int idPassed; // Primer camp = Clau Primària (AUTO_INCREMENT a MariaDB)
    private int userId;
    private int minigameId;
    private String passedDate;

    public PassedMinigame() {
        this.passedDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public PassedMinigame(int userId, int minigameId) {
        this();
        this.userId = userId;
        this.minigameId = minigameId;
    }

    public int getIdPassed() { return idPassed; }
    public void setIdPassed(int idPassed) { this.idPassed = idPassed; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getMinigameId() { return minigameId; }
    public void setMinigameId(int minigameId) { this.minigameId = minigameId; }

    public String getPassedDate() { return passedDate; }
    public void setPassedDate(String passedDate) { this.passedDate = passedDate; }
}