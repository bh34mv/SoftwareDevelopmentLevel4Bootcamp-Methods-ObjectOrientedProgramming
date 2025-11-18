// This assumes that SimpleCircle is defined in a project called Week3.
// Change the name if you've called your project something different.
using Week3;

// Create circle1 using the default value for Radius
var circle1 = new SimpleCircle();
// Specify the Radius for circle2
var circle2 = new SimpleCircle { Radius = 10 };

// Change circle1's radius using the property.
circle1.Radius = 5;

Console.WriteLine($"The area of circle1: {circle1.Area}");
Console.WriteLine($"The perimeter of circle2: {circle2.Perimeter}");

// A more user-friendly message using formatting with 2 decimal places.
Console.WriteLine($"The area of circle with radius {circle2.Radius} cm is {circle2.Area:F2} cm squared.");
