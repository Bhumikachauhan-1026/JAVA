import java.util.Scanner;

public class Vowel{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prompt the user
        System.out.print("Enter a single letter: ");
        char ch = sc.next().charAt(0);   // read first character

        // Convert to lowercase for easy comparison
        ch = Character.toLowerCase(ch);

        // Check if input is a letter
        if (Character.isLetter(ch)) {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println(ch + " is a Vowel.");
            } else {
                System.out.println(ch + " is a Consonant.");
            }
        } else {
            System.out.println("Invalid input! Please enter an alphabet letter.");
        }

        sc.close();
    }
}