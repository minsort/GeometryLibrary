package com.example.lastmodule.shapes;

import com.example.lastmodule.contracts.ThreeDimensionalShape;

public class Cube implements ThreeDimensionalShape {

    private double edgeLength;

    public Cube(double edgeLength) {
        if (edgeLength <= 0) {
            throw new IllegalArgumentException("Длина ребра должна быть больше 0");
        }
        this.edgeLength = edgeLength;
    }

    public double getEdgeLength() {
        return edgeLength;
    }

    public void setEdgeLength(double edgeLength) {
        if (edgeLength <= 0) {
            throw new IllegalArgumentException("Длина ребра должна быть больше 0");
        }
        this.edgeLength = edgeLength;
    }

    @Override
    public double getSurfaceArea() {
        return 6 * edgeLength * edgeLength;
    }

    @Override
    public double getVolume() {
        return edgeLength * edgeLength * edgeLength;
    }
}
