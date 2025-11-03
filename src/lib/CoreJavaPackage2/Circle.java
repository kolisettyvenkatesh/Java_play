package lib.CoreJavaPackage2;

public class Circle {

    public static void main(String[] args) {

    }

    private double radius;

    public Circle(double radius) {
        if (radius < 0) {
            this.radius = 0;
        }

        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return radius * radius * Math.PI;
    }
}

