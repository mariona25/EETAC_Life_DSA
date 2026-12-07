package edu.upc.dsa.domain.models;

public class Minigame {
    private int idMinigame; // Primer camp = Clau Primària (AUTO_INCREMENT a MariaDB)
    private String name;
    private String description;
    private int energyCost;
    private int ectsReward;
    private int coinsReward;

    public Minigame() {}

    public Minigame(String name, String description, int energyCost, int ectsReward, int coinsReward) {
        this.name = name;
        this.description = description;
        this.energyCost = energyCost;
        this.ectsReward = ectsReward;
        this.coinsReward = coinsReward;
    }

    public int getIdMinigame() { return idMinigame; }
    public void setIdMinigame(int idMinigame) { this.idMinigame = idMinigame; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getEnergyCost() { return energyCost; }
    public void setEnergyCost(int energyCost) { this.energyCost = energyCost; }

    public int getEctsReward() { return ectsReward; }
    public void setEctsReward(int ectsReward) { this.ectsReward = ectsReward; }

    public int getCoinsReward() { return coinsReward; }
    public void setCoinsReward(int coinsReward) { this.coinsReward = coinsReward; }

    @Override
    public String toString() {
        return "Minigame [idMinigame=" + idMinigame + ", name=" + name + ", energyCost=" + energyCost
                + ", ectsReward=" + ectsReward + ", coinsReward=" + coinsReward + "]";
    }
}