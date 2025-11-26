package utils;

import geometry.Shape;

public class GeometryUtils {

    public static double convertSquareMetersToCentimeters(double squareMeters){
        return squareMeters * 10000;
    }

    public static double convertSquareCentimetersToMeters(double squareCentimeters){
        return squareCentimeters / 10000;
    }

    public static int compareAreas(Shape shape1, Shape shape2){
        double area1 = shape1.calculateArea();
        double area2 = shape2.calculateArea();

        return Double.compare(area1, area2);

    }

    public static int comparePerimeters(Shape shape1, Shape shape2){
        double perimeter1 = shape1.calculatePerimeter();
        double perimeter2 = shape2.calculatePerimeter();

        return Double.compare(perimeter1, perimeter2);

    }

    //V1.1.0
    public static double calculatePerimeterDifference(Shape shape1, Shape shape2){
        return shape1.calculatePerimeter() - shape2.calculatePerimeter();
    }

}
