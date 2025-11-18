import java.io.*;

class findTriangleArea {

    static double area(double height, double base)
    {
        return (height * base) / 2;
    }

    public static void main(String[] args)
    {
        double height = 10;
        double base = 5;

        System.out.println("Area of the triangle: " + area(height, base));
    }
}