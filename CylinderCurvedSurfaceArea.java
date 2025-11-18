package java_programs_example;
import java.util.*;
public class CurvedSurfaceAreaOfCylinder {
    public static void main(String[] args){
        double radius, height,csa;
        Scanner in=new Scanner(System.in);
 
        System.out.println("Enter the base radius of the Cylinder");
        radius=in.nextDouble();
 
        System.out.println("Enter the height of the Cylinder");
        height=in.nextDouble();
 
        csa= 2*Math.PI*radius*height;
 
        System.out.println("Curved Surface area of the Cylinder = "+csa+" Square units");
    }
}