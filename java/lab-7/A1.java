// Abstract Shape class (demonstrates abstraction and polymorphism)
abstract class Shape {
    // Abstract method to calculate area
    public abstract double area();
}

// Circle class extending Shape
class Circle extends Shape {
    // Encapsulation: private attribute
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Getter and Setter for radius
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("Radius must be positive.");
        }
    }

    // Overriding area() method from Shape
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

// Main class to test Circle
public class A1{
    public static void main(String[] args) {
        // Create Circle object
        Circle c1 = new Circle(7.0);

        // Display radius
        System.out.println("Radius of Circle: " + c1.getRadius());

        // Calculate and display area
        System.out.println("Area of Circle: " + c1.area());

        // Update radius using setter
        c1.setRadius(10.0);
        System.out.println("Updated Radius: " + c1.getRadius());
        System.out.println("Updated Area: " + c1.area());
    }
}
