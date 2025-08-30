package com.taller_solid;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Rectangle(20, 2),
            new Circle(4),
            new Triangle(3, 5)
        };

        AreaCalculator calc = new AreaCalculator();
        double total = calc.sum(shapes);

        System.out.println("Área total = " + total);
    }
}
