package com.example.promeddevicescosting;

public class CalculationResult {
    private int id;
    private int monthlyDataId;
    private String beadwireTypeName;
    private String monthYear;
    private long timestamp;
    private double costPerBeadwire;
    private double wireRopeCost;
    private double sleeveCost;
    private double packagingCost;

    public CalculationResult() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getMonthlyDataId() { return monthlyDataId; }
    public void setMonthlyDataId(int id) { this.monthlyDataId = id; }

    public String getBeadwireTypeName() { return beadwireTypeName; }
    public void setBeadwireTypeName(String name) { this.beadwireTypeName = name; }

    public String getMonthYear() { return monthYear; }
    public void setMonthYear(String monthYear) { this.monthYear = monthYear; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public double getCostPerBeadwire() { return costPerBeadwire; }
    public void setCostPerBeadwire(double cost) { this.costPerBeadwire = cost; }

    public double getWireRopeCost() { return wireRopeCost; }
    public void setWireRopeCost(double cost) { this.wireRopeCost = cost; }

    public double getSleeveCost() { return sleeveCost; }
    public void setSleeveCost(double cost) { this.sleeveCost = cost; }

    public double getPackagingCost() { return packagingCost; }
    public void setPackagingCost(double cost) { this.packagingCost = cost; }
}
