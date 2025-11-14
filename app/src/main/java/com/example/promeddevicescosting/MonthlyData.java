package com.example.promeddevicescosting;

public class MonthlyData {
    private int id;
    private String monthYear; // Format: "January 2025"
    private long timestamp;
    private double cost7x7PerMeter;
    private double cost1x19PerMeter;
    private double costSleevePerSleeve;
    private double costRawMaterialPerKg;
    private double transportationCostPerShipment;
    private int sleevesPerShipment;
    private double costBoxPerBox;
    private double costLidPerLid;

    public MonthlyData() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMonthYear() { return monthYear; }
    public void setMonthYear(String monthYear) { this.monthYear = monthYear; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public double getCost7x7PerMeter() { return cost7x7PerMeter; }
    public void setCost7x7PerMeter(double cost) { this.cost7x7PerMeter = cost; }

    public double getCost1x19PerMeter() { return cost1x19PerMeter; }
    public void setCost1x19PerMeter(double cost) { this.cost1x19PerMeter = cost; }

    public double getCostSleevePerSleeve() { return costSleevePerSleeve; }
    public void setCostSleevePerSleeve(double cost) { this.costSleevePerSleeve = cost; }

    public double getCostRawMaterialPerKg() { return costRawMaterialPerKg; }
    public void setCostRawMaterialPerKg(double cost) { this.costRawMaterialPerKg = cost; }

    public double getTransportationCostPerShipment() { return transportationCostPerShipment; }
    public void setTransportationCostPerShipment(double cost) {
        this.transportationCostPerShipment = cost;
    }

    public int getSleevesPerShipment() { return sleevesPerShipment; }
    public void setSleevesPerShipment(int count) { this.sleevesPerShipment = count; }

    public double getCostBoxPerBox() { return costBoxPerBox; }
    public void setCostBoxPerBox(double cost) { this.costBoxPerBox = cost; }

    public double getCostLidPerLid() { return costLidPerLid; }
    public void setCostLidPerLid(double cost) { this.costLidPerLid = cost; }
}