import java.util.Scanner;

public class A4{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();

        A4 ad = new A4();
        ad.Number(n);
        sc.close();
    }

    void Number(int n) {

        for (int i = 0; i < 5; i++) {
            if (n % i == 0) {
                System.out.println("Prime");
            } else {
                System.out.println("Not Prime");
            }
        }
    }

}
