package com.example.promeddevicescosting;

public class BeadwireType {
    private int id;
    private String name;
    private String wireRopeType; // "7x7" or "1x19"
    private double wireRopeLength; // meters
    private int boxReuseCount;
    private int lidReuseCount;
    private int averageBeadwiresPerBox;
    private double sleevesPerKgRod;

    public BeadwireType() {}

    public BeadwireType(String name, String wireRopeType, double wireRopeLength,
                        int boxReuseCount, int lidReuseCount,
                        int averageBeadwiresPerBox, double sleevesPerKgRod) {
        this.name = name;
        this.wireRopeType = wireRopeType;
        this.wireRopeLength = wireRopeLength;
        this.boxReuseCount = boxReuseCount;
        this.lidReuseCount = lidReuseCount;
        this.averageBeadwiresPerBox = averageBeadwiresPerBox;
        this.sleevesPerKgRod = sleevesPerKgRod;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getWireRopeType() { return wireRopeType; }
    public void setWireRopeType(String wireRopeType) { this.wireRopeType = wireRopeType; }

    public double getWireRopeLength() { return wireRopeLength; }
    public void setWireRopeLength(double wireRopeLength) { this.wireRopeLength = wireRopeLength; }

    public int getBoxReuseCount() { return boxReuseCount; }
    public void setBoxReuseCount(int boxReuseCount) { this.boxReuseCount = boxReuseCount; }

    public int getLidReuseCount() { return lidReuseCount; }
    public void setLidReuseCount(int lidReuseCount) { this.lidReuseCount = lidReuseCount; }

    public int getAverageBeadwiresPerBox() { return averageBeadwiresPerBox; }
    public void setAverageBeadwiresPerBox(int averageBeadwiresPerBox) {
        this.averageBeadwiresPerBox = averageBeadwiresPerBox;
    }

    public double getSleevesPerKgRod() { return sleevesPerKgRod; }
    public void setSleevesPerKgRod(double sleevesPerKgRod) {
        this.sleevesPerKgRod = sleevesPerKgRod;
    }
}