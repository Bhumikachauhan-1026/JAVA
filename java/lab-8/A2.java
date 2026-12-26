import java.util.Scanner;
class MyClass {
    private int id; 
    private static int count = 0; 


    public MyClass(int id) {
        this.id = id;
        count++;
    }

    public void display() {
        System.out.println("Object ID: " + id);
    }

    public static void displayCount() {
        System.out.println("Total objects created: " + count);
    }
}

public class A2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of objects: ");
        int n = sc.nextInt();

        MyClass[] objects = new MyClass[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter ID for object " + (i + 1) + ": ");
            int id = sc.nextInt();
            objects[i] = new MyClass(id);
        }

        System.out.println("\nDisplay all objects:");
        for (MyClass obj : objects) {
            obj.display();
        }
        MyClass.displayCount();

        sc.close();
    }
}