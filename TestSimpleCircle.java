public class TestSimpleCircle {
	public static void main(String[] args) {
		// Create circle with radius 1.
		SimpleCircle circle1 = new SimpleCircle();
		System.out.println("The area of the circle of radius " + circle1.radius + " is " + circle.getArea());
		
		// Create circle with radius 25.
		SimpleCircle circle2 = new SimpleCircle(25);
		System.out.println("The area of the circle of radius " + circle2.radius + " is " + circle2.getArea());
		
		// Create circle with radius 125.
		SimpleCircle circle3 = new SimpleCircle(125);
		System.out.println("The area of the circle of radius " + circle3.radius + " is " + circle3.getArea());
		
		// Modify circle radius.
		circle2.radius = 100;
		System.out.println("The area of the circle or radius " + circle2.radius + " is " + circle2.getArea());
	}
}

// Define the circle class with two constructors.
class SimpleCircle {
	double radius;
	
	// Construct circle with radius 1.
	SimpleCircle() {
		radius = 1;
	}
	
	// Construct circle with specified radius.
	SimpleCircle(double newRadius) {
		radius = newRadius;
	}
	
	// Return area of circle.
	double getArea() {
		return radius * radius * Math.PI;
	}
	
	// Set new radius for circle.
	void setRadius(double newRadius) {
		radius = newRadius;
	}
}