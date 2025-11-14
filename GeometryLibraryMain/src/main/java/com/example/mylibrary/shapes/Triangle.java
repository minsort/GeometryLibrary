package com.example.mylibrary.shapes;

import com.example.mylibrary.contracts.PolygonCalculable;
import com.example.mylibrary.contracts.ShapeCalculable;

public class Triangle implements ShapeCalculable, PolygonCalculable {
    private final double sideA;
    private final double sideB;
    private final double sideC;

    public Triangle(double sideA, double sideB, double sideC) {
        if (!isValidTriangle(sideA, sideB, sideC)) {
            throw new IllegalArgumentException("Недопустимые стороны треугольника");
        }
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    public double getSideA() {
        return sideA;
    }

    public double getSideB() {
        return sideB;
    }

    public double getSideC() {
        return sideC;
    }

    private boolean isValidTriangle(double a, double b, double c) {
        return a > 0 && b > 0 && c > 0 &&
                a + b > c &&
                a + c > b &&
                b + c > a;
    }

    @Override
    public double getPerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public double getArea() {
        double halfMeter = getHalfMeter(sideA, sideB, sideC);

        return Math.sqrt(halfMeter * (halfMeter - sideA) * (halfMeter - sideB) * (halfMeter - sideC));
    }

    private double getHalfMeter(double sideA, double sideB, double sideC) {
        return (sideA + sideB + sideC) / 2;
    }
}
