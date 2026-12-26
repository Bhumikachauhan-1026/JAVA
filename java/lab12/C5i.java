import java.util.Scanner;
class ABC extends Exception {
    public ABC(String message) {
        super(message);
    }
}
public class C5i{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter a number : ");
            int num = sc.nextInt();
            if (num < 10 || num > 50) {
                throw new ABC("Number out of range! Must be between 10 and 50.");
            }
            int square = num * num;
            System.out.println("Square of " + num + " is: " + square);
        }
        catch(ABC e){
            System.out.println("Exception: " + e.getMessage());
        }
        catch(Exception e){
            System.out.println("Invalid Input . Please Enter an Integer");
        }
        finally{
            sc.close();
        }
    }
}
