package Week3;

public class SimpleCircle {
    private double radius;

    public SimpleCircle() {
        this.radius = 1.0;
        System.out.println("Called the no arg constructor. The radius is " + radius);
        // Question: Can you suggest how we might get rid of this constructor?
    }

    public SimpleCircle(double radius) {
        this.radius = radius;
        System.out.println("Called the single arg constructor. The radius is " + radius);
        // Question: Why does the IDE show radius in white above but in pink in the previous method?
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}