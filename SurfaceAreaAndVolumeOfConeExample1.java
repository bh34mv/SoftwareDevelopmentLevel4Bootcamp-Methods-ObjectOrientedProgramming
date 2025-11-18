import java.io.*;

class GFG {
    public static void main(String[] args)
    {
        // specify radius and height of cone
        double R = 6, H = 8;

        // calculate slant height S
        double S = Math.sqrt(R * R + H * H);

        // calculate surface area of cone
        double SurfaceArea
            = (Math.PI * R * R) + (Math.PI * R * S);

        // calculate volume of cone
        double Volume = (Math.PI * R * R * H) / 3;

        System.out.println("Surface area of cone is: " + SurfaceArea);

        System.out.println("Volume of cone is: " + Volume);
    }
}