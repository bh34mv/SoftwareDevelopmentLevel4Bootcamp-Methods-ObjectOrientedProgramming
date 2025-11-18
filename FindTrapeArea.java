import java.io.*;

class findTrapeArea {
    public static void main(String[] args)
    {
        double base_1 = 10.00;
        double base_2 = 20.00;
        double height = 50.00;

        // formula for calculating the area
        double area = ((base_1 + base_2) * height) / 2;

        // displaying the area
        System.out.println("Area of the trapezium = " + area);
    }
}