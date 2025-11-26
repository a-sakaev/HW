package main.java.geometry3d;

import geometry3d.ThreeDShape;

public class Sphere implements ThreeDShape {

    private double radius;

    @Override
    public double calculateVolume() {
        return 4.0 / 3.0 * Math.PI * Math.pow(radius, 3);
    }

    public double getRadius() {
        return radius;
    }

    public Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateSurfaceArea() {
        return 4 * Math.PI * Math.sqrt(radius);
    }

    //V1.1.0

    public void setRadius(double radius) {
        this.radius = radius;
    }
}
