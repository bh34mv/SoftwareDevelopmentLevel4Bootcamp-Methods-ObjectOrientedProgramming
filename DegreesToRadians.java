import java.io.*; 
import java.util.*; 

class DegreesToRadians { 
    
static double Convert(double degrees)
{
    double pi = 3.14159265359;
    
    return (degrees * (pi / 180));
}

public static void main(String[] args) 
{ 
    double degrees = 58;
    double radians = Convert(degrees);
    
    System.out.printf("Angle in radians is " + radians);
} 
}