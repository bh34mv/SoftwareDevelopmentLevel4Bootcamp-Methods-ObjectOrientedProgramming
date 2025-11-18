import java.io.*; 
import java.util.*; 

class RadiansToDegrees { 
    
static double Convert(double radians)
{
    double pi = 3.14159265359;
    
    return (radians * (pi * 180));
}

public static void main(String[] args) 
{ 
    double radians = 0.05;
    double degrees = Convert(radians);
    
    System.out.printf("Angle in degrees is " + degrees);
} 
}