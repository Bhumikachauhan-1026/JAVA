import java.util.Scanner;

public class C7{

    // Method to check if a number is prime
    static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                return false; // Not prime
            }
        }
        return true; // Prime
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // User can enter range (optional)
        System.out.print("Enter starting number (>=100): ");
        int start = sc.nextInt();
        System.out.print("Enter ending number (<=999): ");
        int end = sc.nextInt();

        System.out.println("3-digit prime numbers between " + start + " and " + end + ":");

        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
