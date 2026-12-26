import java.util.Scanner;

class Student {
    // Attributes
    private String name;
    private int roll_no;
    private double SPI;
    private String course;

    // Getter methods
     String getName() {
        return name;
    }

     int getRollNo() {
        return roll_no;
    }

    double getSPI() {
        return SPI;
    }

     String getCourse() {
        return course;
    }

    // Setter methods
    void setName(String name) {
        this.name = name;
    }

     void setRollNo(int roll_no) {
        this.roll_no = roll_no;
    }

    void setSPI(double SPI) {
        this.SPI = SPI;
    }

    void setCourse(String course) {
        this.course = course;
    }

    // Display method
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll_no);
        System.out.println("SPI: " + SPI);
        System.out.println("Course: " + course);
        System.out.println("---------------------------");
    }
}

public class A1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create array of 3 students
        Student[] students = new Student[3];

        // Input details for 3 students
        for (int i = 0; i < 3; i++) {
            students[i] = new Student();

            System.out.println("Enter details for Student " + (i + 1) + ":");

            System.out.print("Name: ");
            students[i].setName(sc.nextLine());

            System.out.print("Roll No: ");
            students[i].setRollNo(sc.nextInt());

            System.out.print("SPI: ");
            students[i].setSPI(sc.nextDouble());
            sc.nextLine(); // consume newline

            System.out.print("Course: ");
            students[i].setCourse(sc.nextLine());

            System.out.println();
        }

        // Display details of all students
        System.out.println("=== Student Details ===");
        for (int i = 0; i < 3; i++) {
            students[i].displayInfo();
        }

        sc.close();
    }
}
