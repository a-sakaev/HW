package geometry;

public class Rectangle implements Shape{

    private double height;
    private double weight;

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public Rectangle(double height, double weight) {
        this.height = height;
        this.weight = weight;
    }

    @Override
    public double calculateArea() {
        return weight * height;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (weight + height);
    }

    //V1.1.0

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setHeight(double height) {
        this.height = height;
    }
}
