package edu.upc.dsa.domain.models;

public class RankingDTO {
    private int rank;
    private String username;
    private int ects;
    private int coins;
    private boolean graduated;
    private String graduationDate;

    public RankingDTO() {}

    public RankingDTO(int rank, String username, int ects, int coins, boolean graduated, String graduationDate) {
        this.rank = rank;
        this.username = username;
        this.ects = ects;
        this.coins = coins;
        this.graduated = graduated;
        this.graduationDate = graduationDate;
    }

    public int getRank() { return rank; }
    public void setRank(int rank) { this.rank = rank; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public int getEcts() { return ects; }
    public void setEcts(int ects) { this.ects = ects; }

    public int getCoins() { return coins; }
    public void setCoins(int coins) { this.coins = coins; }

    public boolean isGraduated() { return graduated; }
    public void setGraduated(boolean graduated) { this.graduated = graduated; }

    public String getGraduationDate() { return graduationDate; }
    public void setGraduationDate(String graduationDate) { this.graduationDate = graduationDate; }
}