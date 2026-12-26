import java.util.Scanner;

public class B5 {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter size:");
    int size=sc.nextInt();

    int []arr=new int[size];
    
    for(int i=0;i<arr.length;i++){
        System.out.println("Enter arr["+i+"]:");
        arr[i] = sc.nextInt();
        }
        sc.close();
    }
     // Method to print pattern using array
    static void printPattern(String word) {
        // Create an array to store substrings
        String[] arr = new String[word.length()];

        // Fill array with substrings
        for (int i = 0; i < word.length(); i++) {
            arr[i] = word.substring(0, i + 1);
        }

        // Print array elements
        for (String s : arr) {
            System.out.println(s);
        }
    }

}
