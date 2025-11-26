package geometry;
public class Circle implements Shape {

    //V1.0.0
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }


    @Override
    public double calculateArea() {
        return radius * Math.PI * Math.PI;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    public double getRadius() {
        return radius;
    }

    //V1.1.0
    public void setRadius(double radius) {
        this.radius = radius;
    }
}
