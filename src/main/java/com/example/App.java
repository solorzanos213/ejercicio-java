package com.example;

public class App {

    public static void main(String[] args) {

        System.out.println("Demostración de métodos");

        Metodos.saludar();

        int resultado = Metodos.sumar(5, 3);
        System.out.println("Resultado de la suma: " + resultado);

        System.out.println("\nDemostración de arreglos");

        Arreglos.ejemploArreglo();
    }
}