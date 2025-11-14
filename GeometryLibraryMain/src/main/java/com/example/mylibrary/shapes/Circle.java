package com.example.mylibrary.shapes;

import com.example.mylibrary.contracts.ShapeCalculable;

public class Circle implements ShapeCalculable {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

}
