import java.util.Scanner;

public class B4i{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter first number(Num1):");
            String input1 = sc.nextLine();
            int num1 = Integer.parseInt(input1); 

            System.out.println("Enter second number(Num2):");
            String input2 = sc.nextLine();
            int num2 = Integer.parseInt(input2);

            int result = num1 / num2;
            System.out.println("Result of division: " + result);
        }
        catch (NumberFormatException e) {
            System.out.println("Exception: Invalid input. Please enter integers only.");
        }
        catch (ArithmeticException e) {
            System.out.println("Exception division by zero is not allowed.");
        }
        finally {
            sc.close();
        }
    }
}
