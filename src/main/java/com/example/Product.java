package com.example;

public class Product {

    // Atributos (variables privadas)
    private String id;
    private String name;
    private double price;
    private int stock;

    // Constructor
    public Product(String id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // GETTERS

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // SETTERS

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if(price >= 0){
            this.price = price;
        }
    }

    public void setStock(int stock) {
        if(stock >= 0){
            this.stock = stock;
        }
    }

    // Metodo toString
    @Override
    public String toString() {
        return "Producto [ID: " + id +
                ", Nombre: " + name +
                ", Precio: " + price +
                ", Stock: " + stock + "]";
    }
}