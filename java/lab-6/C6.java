import java.util.Scanner;

public class C6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input string from user
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Find length of string
        int length = str.length();
        System.out.println("Length of the string: " + length);

        // Find starting index of second half
        int halfIndex = length / 2;

        // Print second half of the string
        String secondHalf = str.substring(halfIndex);
        System.out.println("Second half of the string: " + secondHalf);

        sc.close();
    }
}