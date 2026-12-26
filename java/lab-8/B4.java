import java.util.Scanner;

class Area {
    public static final double PI = 3.14159;
    private double radius;
    public Area(double radius) {
        this.radius = radius;
    }
    public double calculateArea() {
        return PI * radius * radius;
    }
    public void displayDetails() {
        System.out.println("Radius: " + radius);
        System.out.println("Area of Circle: " + calculateArea());
        System.out.println("");
    }
}

public class B4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Area[] circles = new Area[3];

        for (int i = 0; i < circles.length; i++){
            System.out.print("Enter radius for Circle " + (i + 1) + ": ");
            double r = sc.nextDouble();
            circles[i] = new Area(r);
        }
        System.out.println("\n--- Circle Areas ---");
        for (Area circle : circles) {
            circle.displayDetails();
        }
        sc.close();
    }
}