package com.example.models;

import java.math.BigDecimal;

public class Product {
    int id;
    String name;
    BigDecimal price;
    int quantity;
    String descripton;

    public Product() {}

    public Product(String name, BigDecimal price, int quantity, String descripton) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.descripton = descripton;
    }

    public Product(int id, String name, BigDecimal price, int quantity, String descripton) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.descripton = descripton;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getDescripton() {
        return descripton;
    }

    public void setDescripton(String descripton) {
        this.descripton = descripton;
    }
    
    
    
}
