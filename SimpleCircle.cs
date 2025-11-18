// This assumes that SimpleCircle is defined in a project called Week3.
// Change the name if you've called your project something different.
namespace Week3
{
    public class SimpleCircle
    {
        // Using a Radius property instead of the getRadius/setRadius
        // methods that we saw in the Java example.
        // We can also set a default value of 1 that will be used
        // unless another value is supplied when the object is created.
        public double Radius { get; set; } = 1;

        // Read-only properties for Area and Perimeter.
        public double Area => Math.PI * Radius * Radius;
        public double Perimeter => 2 * Math.PI * Radius;
    }
}
