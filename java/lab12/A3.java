import java.util.Scanner;
class Age extends Exception{
    public Age(String message){
        super(message);
    }
}
public class A3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();
            if (age < 18) {
                throw new Age("Age must be 18 or above. You entered: " + age);
            }
            System.out.println("Access granted. Your age is: " + age);
        } 
        catch (Age e) {
            System.out.println("Caught Exception: " + e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("Invalid input. Please enter a valid number.");
        } 
        finally {
            sc.close();
        }
    }
}
