class SimpleRectangle {
    private double width;
    private double height;

    public SimpleRectangle() {
        this.width = 1.0;
        this.height = 1.0;
    }
 
    public SimpleRectangle(double width, double height) {
        this.height = height;
        this.width = width;
    }
 
    public double getHeight() {
        return height;
    }
 
    public void setHeight(double height) {
        this.height = height;
    }
 
    public double getWidth() {
        return width;
    }
 
    public void setWidth(double width) {
        this.width = width;
    }
 
    public double getArea() {
        return  width * height;
    }

    public double getPerimeter() {
        return (width + height) * 2;
    }
}

class Main {
     public static void main(String[] args) 
     {
       var rect = new SimpleRectangle();
       System.out.println("The width of rectangle: " + rect.getWidth());
       System.out.println("The height of rectangle " + rect.getHeight());
       System.out.println("The area of rectangle: " + rect.getArea());
       System.out.println("the perimeter of rectangle: " + rect.getPerimeter());
    }