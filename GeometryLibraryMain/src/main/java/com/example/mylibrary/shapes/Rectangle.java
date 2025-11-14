package com.example.mylibrary.shapes;

import com.example.mylibrary.contracts.PolygonCalculable;
import com.example.mylibrary.contracts.ShapeCalculable;

public class Rectangle implements ShapeCalculable, PolygonCalculable {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        if (!isValidRectangle(width, height)) {
            throw new IllegalArgumentException("Ширина и высота прямоугольника должны быть больше 0");
        }
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    private boolean isValidRectangle(double width, double height) {
        return width > 0 && height > 0;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public double getArea() {
        return width * height;
    }
}
