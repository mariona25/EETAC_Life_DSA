package edu.upc.dsa.domain.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UserBadge {
    private int idUserBadge; // Primer camp = Clau Primària (AUTO_INCREMENT)
    private int userId;
    private int badgeId;
    private String unlockedDate;

    public UserBadge() {
        this.unlockedDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public UserBadge(int userId, int badgeId) {
        this();
        this.userId = userId;
        this.badgeId = badgeId;
    }

    public int getIdUserBadge() { return idUserBadge; }
    public void setIdUserBadge(int idUserBadge) { this.idUserBadge = idUserBadge; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getBadgeId() { return badgeId; }
    public void setBadgeId(int badgeId) { this.badgeId = badgeId; }

    public String getUnlockedDate() { return unlockedDate; }
    public void setUnlockedDate(String unlockedDate) { this.unlockedDate = unlockedDate; }
}