import java.io.Serializable;

class Student implements Serializable {
    private int rollNo;
    private String name;
    private int age;

    public Student(int rollNo, String name, int age) {
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name + ", Age: " + age;
    }
}
import java.io.*;
import java.util.Scanner;

public class StudentManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "students.txt";

        try {
            // Writing student info to file
            FileOutputStream fos = new FileOutputStream(fileName);
            DataOutputStream dos = new DataOutputStream(fos);

            System.out.print("Enter number of students: ");
            int n = sc.nextInt();
            sc.nextLine(); // consume newline

            for (int i = 0; i < n; i++) {
                System.out.println("Enter details for student " + (i + 1));
                System.out.print("Roll No: ");
                int roll = sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                // Write to file
                dos.writeInt(roll);
                dos.writeUTF(name);
                dos.writeInt(age);
            }
            dos.close();
            fos.close();

            // Reading student info from file
            FileInputStream fis = new FileInputStream(fileName);
            DataInputStream dis = new DataInputStream(fis);

            System.out.println("\n--- Student Information from File ---");
            while (dis.available() > 0) {
                int roll = dis.readInt();
                String name = dis.readUTF();
                int age = dis.readInt();
                System.out.println("Roll No: " + roll + ", Name: " + name + ", Age: " + age);
            }

            dis.close();
            fis.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
