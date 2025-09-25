package com.garage.model;

public class Vehicle {
    private int id;
    private String plate;
    private String brand;
    private String model;
    private int year;
    private String owner;
    private String color;

    public Vehicle(int id, String plate, String brand, String model, int year, String owner, String color) {
        this.id = id;
        this.plate = plate;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.owner = owner;
        this.color = color;
    }

    // Getters
    public int getId() { return id; }
    public String getPlate() { return plate; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getOwner() { return owner; }
    public String getColor() { return color; }

    // Setters
    public void setPlate(String plate) { this.plate = plate; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setModel(String model) { this.model = model; }
    public void setYear(int year) { this.year = year; }
    public void setOwner(String owner) { this.owner = owner; }
    public void setColor(String color) { this.color = color; }
}
