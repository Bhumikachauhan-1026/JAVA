import java.util.Scanner;

public class A2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Example 1
        System.out.print("Enter value for a (Example 1): ");
        int a = sc.nextInt();
        int b = a++ + a;
        System.out.println("Example 1 Output: a = " + a + ", b = " + b);

        // Example 2
        System.out.print("Enter value for x (Example 2): ");
        int x = sc.nextInt();
        int y = x + x + x;
        System.out.println("Example 2 Output: x = " + x + ", y = " + y);

        // Example 3
        System.out.print("Enter value for j (Example 3): ");
        int j = sc.nextInt();
        j = j + j + j;
        System.out.println("Example 3 Output: j = " + j);

        // Example 4
        System.out.print("Enter value for i (Example 4): ");
        int i = sc.nextInt();
        int m = i + i++ + i;
        System.out.println("Example 4 Output: i = " + i + ", j = " + m);

        // Example 5
        System.out.print("Enter value for i (Example 5): ");
        int n = sc.nextInt();
        System.out.print("Enter value for d (Example 5): ");
        int d = sc.nextInt();
        int e = n + --d * ++n;
        System.out.println("Example 5 Output: i = " + n + ", d = " + d + ", e = " + e);

        // Example 6
        System.out.print("Enter value for x (Example 6): ");
        int x1 = sc.nextInt();
        int y1 = x1-- + --x1 + x1++;
        System.out.println("Example 6 Output: x1 = " + x1 + ", y1 = " + y1);

        // Example 7
        System.out.print("Enter value for a (Example 7): ");
        int a1 = sc.nextInt();
        int b1 = ++a1 + a1++ + a1--;
        System.out.println("Example 7 Output: a1 = " + a1 + ", b1 = " + b1);

        // Example 8
        System.out.print("Enter value for j (Example 8): ");
        int j1 = sc.nextInt();
        int k = ++j1 + ++j1;   // k must be declared
        System.out.println("Example 8 Output: k = " + k);

        // Example 9
        System.out.print("Enter value for m1 (Example 9): ");
        int m1 = sc.nextInt();
        int l = m1++ + ++m1 + m1++ + ++m1;
        System.out.println("Example 9 Output: m1 = " + m + ", l = " + l);

        // Example 10
        System.out.print("Enter value for i1 (Example 10): ");
        int i1 = sc.nextInt();
        int n1 = i1++ + ++i1 * i1++;
        System.out.println("Example 10 Output: i1 = " + i1 + ", n1 = " + n1); 
         
        // Example 11
        System.out.print("Enter value for x2 (Example 11): ");
        int x2 = sc.nextInt();
        x2 = x2++ + x2++ + ++x2 + x2--;
        System.out.println("Example 11 Output: x2 = " + x2);

        // Example 12
        System.out.print("Enter values for a2 and b2 (Example 12): ");
        int a2 = sc.nextInt();
        int b2 = sc.nextInt();
        int c1 = a2++ + ++a2 * b2-- - --b2;
        System.out.println("Example 12 Output: a2 = " + a2 + ", b2 = " + b2 + ", c1 = " + c1);

        // Example 13
        System.out.print("Enter value for i (Example 13): ");
        int i2 = sc.nextInt();
        int j2 = i2++ + i2++ + i2++ + ++i2;   // j2 must be declared
        System.out.println("Example 13 Output: j2 = " + j2);

        // Example 14
        System.out.print("Enter value for m2 (Example 14): ");
        int m2 = sc.nextInt();
        int n2 = ++m2 + m2++ + --m2;
        System.out.println("Example 14 Output: m2 = " + m2 + ", n2 = " + n2);

        // Example 15
        System.out.print("Enter value for l1 (Example 15): ");
        int l1 = sc.nextInt();
        int q1 = l1++ + ++l1 + l1;
        System.out.println("Example 15 Output: l1 = " + l1 + ", q1 = " + q1);

        // Example 16
        System.out.print("Enter value for a3 (Example 16): ");
        int a3 = sc.nextInt();
        int b3 = a3++ + a3++ + a3++;
        System.out.println("Example 16 Output: a3 = " + a3 + ", b3 = " + b3);

        // Example 17
        System.out.print("Enter value for i3 (Example 17): ");
        int i3 = sc.nextInt();
        int j3 = i3++ + i3++ + ++i3 * i3--;
        System.out.println("Example 17 Output: i3 = " + i3 + ", j3 = " + j3);

        // Example 18
        System.out.print("Enter value for x3 (Example 18): ");
        int x3 = sc.nextInt();
        int y3 = x3-- - --x3 + ++x3 * x3++;
        System.out.println("Example 18 Output: x3 = " + x3 + ", y3 = " + y3);

        // Example 19
        System.out.print("Enter value for m3 (Example 19): ");
        int m3 = sc.nextInt();
        int n3 = ++m3 * m3++ - --m3 + m3--;
        System.out.println("Example 19 Output: m3 = " + m3 + ", n3 = " + n3);

        // Example 20
        System.out.print("Enter value for p (Example 20): ");
        int p = sc.nextInt();
        int q = ++p + p++ + --p + p--;
        System.out.println("Example 20 Output: p = " + p + ", q = " + q);



        sc.close();
    }
}