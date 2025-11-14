package com.example.mymodule.service;

public class ConversionMeasurementUnits {
    public static double convert(double unit) {
        if (unit <= 0) {
            throw new IllegalArgumentException("Значение должно быть больше 0");
        }
        return unit / 254;
    }
}
