package edu.upc.dsa.domain.models;

import java.sql.Timestamp;
import java.util.Date;

public class PassedMinigame {
    private int idPassed; // Primer camp = Clau Primària (AUTO_INCREMENT a MariaDB)
    private int userId;
    private int minigameId;
    private Timestamp passedDate;

    public PassedMinigame() {
        this.passedDate = new Timestamp(new Date().getTime());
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

    public Timestamp getPassedDate() { return passedDate; }
    public void setPassedDate(Timestamp passedDate) { this.passedDate = passedDate; }
}