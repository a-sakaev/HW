package geometry3d;

public class Cube implements ThreeDShape{

    private double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public double calculateVolume() {
        return Math.pow(side, 3);
    }

    @Override
    public double calculateSurfaceArea() {
        return 6 * Math.sqrt(side);
    }

    //V1.1.0
    public void setSide(double side) {
        this.side = side;
    }
}
