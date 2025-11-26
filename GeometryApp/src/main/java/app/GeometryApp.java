package app;

import geometry.Circle;
import geometry.Shape;
import geometry.Triangle;
import geometry3d.ThreeDShape;
import main.java.geometry3d.Sphere;
import utils.GeometryUtils;

public class GeometryApp {
    public static void main(String[] args){

        Shape circle = new Circle(10);
        Shape triangle = new Triangle(5, 7, 9);

        ThreeDShape sphere = new Sphere(9);

        System.out.println(circle.calculateArea());
        System.out.println(triangle.calculateArea());
        System.out.println(GeometryUtils.convertSquareCentimetersToMeters(circle.calculateArea()));

        System.out.println(sphere.calculateSurfaceArea());
        System.out.println(sphere.calculateVolume());

    }
}
