package Week3;

public class Main {
    public static void main(String[] args) {
        var circle1 = new SimpleCircle();
        var circle2 = new SimpleCircle(10);

        circle1.setRadius(5);

        System.out.println("The area of circle1: " + circle1.getArea());
        System.out.println("The perimeter of circle2: " + circle2.getPerimeter());

        // A more user-friendly message
        // Could we improve the names of the getRadius and getArea methods?
        System.out.println("The area of circle with radius " + circle1.getRadius()
                +  "cm is " + String.format("%.2f", circle1.getArea()) + " cm squared.");

        // Using printf to reduce the amount of code we need to write
        System.out.printf("The area of circle with radius %.2f cm is %.2f cm squared",
                circle2.getRadius(), circle2.getArea());
    }
}