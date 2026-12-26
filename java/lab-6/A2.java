import java.util.Scanner;

// Cube class
class Cube {
    private double height;
    private double width;
    private double depth;

    // Getter and Setter methods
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

    public double getDepth() {
        return depth;
    }

    public void setDepth(double depth) {
        this.depth = depth;
    }

    // Method to calculate volume
    public double volume() {
        return height * width * depth;
    }

    // Method to display cube details
    public void displayCube() {
        System.out.println("Height: " + height);
        System.out.println("Width: " + width);
        System.out.println("Depth: " + depth);
        System.out.println("Volume: " + volume());
        System.out.println("---------------------------");
    }
}

// Main class
public class A2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create array of 2 cubes
        Cube[] cubes = new Cube[2];

        // Input details for each cube
        for (int i = 0; i < cubes.length; i++) {
            cubes[i] = new Cube();

            System.out.println("Enter details for Cube " + (i + 1));

            System.out.print("Enter Height: ");
            double height = sc.nextDouble();

            System.out.print("Enter Width: ");
            double width = sc.nextDouble();

            System.out.print("Enter Depth: ");
            double depth = sc.nextDouble();

            // Assign values using setters
            cubes[i].setHeight(height);
            cubes[i].setWidth(width);
            cubes[i].setDepth(depth);

            System.out.println();
        }

        // Display details of all cubes
        System.out.println("----- Cube Details -----");
        for (Cube cube : cubes) {
            cube.displayCube();
        }

        sc.close();
    }
}
