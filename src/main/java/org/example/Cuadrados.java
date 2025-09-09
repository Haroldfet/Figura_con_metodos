package org.example;

public class Cuadrados implements FiguraConMetodos {
    private double lado;

    public Cuadrados(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * lado;
    }
}