package com.example.project_1.model;

public class Product {
    public final int id;
    public final String name;
    public final String description;
    public final String category;
    public final String imageName;
    public final double price;

    public Product(int id, String name, String description, String category,
                   String imageName, double price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.imageName = imageName;
        this.price = price;
    }
}
