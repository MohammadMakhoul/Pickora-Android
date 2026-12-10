package com.example.project_1.model;

public class CartLine {
    public final Product product;
    public int quantity;

    public CartLine(Product product) {
        this.product = product;
        this.quantity = 1;
    }
}
