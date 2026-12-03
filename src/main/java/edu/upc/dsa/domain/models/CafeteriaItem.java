package edu.upc.dsa.domain.models;

public class CafeteriaItem {
    private int idItem;
    private String name;
    private int priceCoins;
    private int energyRecovery;

    public CafeteriaItem() {}

    public CafeteriaItem(int idItem, String name, int priceCoins, int energyRecovery) {
        this.idItem = idItem;
        this.name = name;
        this.priceCoins = priceCoins;
        this.energyRecovery = energyRecovery;
    }

    public CafeteriaItem(String name, int priceCoins, int energyRecovery) {
        this();
        this.name = name;
        this.priceCoins = priceCoins;
        this.energyRecovery = energyRecovery;
    }

    public int getIdItem() { return idItem; }
    public void setIdItem(int idItem) { this.idItem = idItem; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getPriceCoins() { return priceCoins; }
    public void setPriceCoins(int priceCoins) { this.priceCoins = priceCoins; }

    public int getEnergyRecovery() { return energyRecovery; }
    public void setEnergyRecovery(int energyRecovery) { this.energyRecovery = energyRecovery; }

    @Override
    public String toString() {
        return "CafeteriaItem [idItem=" + idItem + ", name=" + name + ", priceCoins=" + priceCoins + ", energyRecovery=" + energyRecovery + "]";
    }
}