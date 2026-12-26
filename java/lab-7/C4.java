// Complex.java
class Complex {
    // Encapsulation: private data members
    private double real;
    private double imaginary;

    // Default constructor
    public Complex() {
        this.real = 0.0;
        this.imaginary = 0.0;
    }

    // Parameterized constructor (overloaded)
    public Complex(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    // Copy constructor (overloaded)
    public Complex(Complex other) {
        this.real = other.real;
        this.imaginary = other.imaginary;
    }

    // Getter methods
    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }

    // Method to add two complex numbers
    public Complex add(Complex other) {
        double newReal = this.real + other.real;
        double newImaginary = this.imaginary + other.imaginary;
        return new Complex(newReal, newImaginary);
    }

    // Method to display complex number
    public void display() {
        if (imaginary >= 0) {
            System.out.println(real + " + " + imaginary + "i");
        } else {
            System.out.println(real + " - " + Math.abs(imaginary) + "i");
        }
    }
}

// Main class to test Complex
public class C4{
    public static void main(String[] args) {
        // Using different constructors
        Complex c1 = new Complex(3, 4);       // parameterized
        Complex c2 = new Complex(5, -2);      // parameterized
        Complex c3 = new Complex();           // default
        Complex c4 = new Complex(c1);         // copy constructor

        // Display complex numbers
        System.out.print("c1 = "); c1.display();
        System.out.print("c2 = "); c2.display();
        System.out.print("c3 = "); c3.display();
        System.out.print("c4 (copy of c1) = "); c4.display();

        // Add two complex numbers
        Complex sum = c1.add(c2);
        System.out.print("Sum of c1 and c2 = "); sum.display();
    }
}