class surfaceareaandvolumeofsphere {
    public static void main(String[] args)
    {
        double r = 5.0, surfacearea = 5.0, volume = 5.0;
        surfacearea = 4 * 3.14 * (r * r);
        volume = ((double)4 / 3) * 3.14 * (r * r * r);
      
        System.out.println("Surface area of sphere = " + surfacearea);
        System.out.println("Volume of sphere = " + volume);
    }
}