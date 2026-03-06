package com.example;

public class Main {

    public static void main(String[] args) {

        // Crear objetos
        Product product1 = new Product("P123", "Laptop", 1200.0, 50);
        Product product2 = new Product("P456", "Mouse", 25.5, 100);

        // Usar setters para modificar datos
        product1.setPrice(1100.0);
        product2.setStock(90);

        // Usar getters para mostrar información
        System.out.println("Nombre producto 1: " + product1.getName());
        System.out.println("Precio producto 1: " + product1.getPrice());

        System.out.println("Nombre producto 2: " + product2.getName());
        System.out.println("Stock producto 2: " + product2.getStock());

        // Mostrar objeto completo usando toString
        System.out.println(product1);
        System.out.println(product2);
    }
}