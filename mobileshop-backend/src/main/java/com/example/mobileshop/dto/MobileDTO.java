package com.example.mobileshop.dto;

public class MobileDTO {
    private Long id;
    private String brand;
    private String model;
    private double price;
    private int stock;
    // Constructor
    public MobileDTO(Long id, String brand, String model, double price, int
            stock) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.stock = stock;
    }
    // Getters
    public Long getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
}