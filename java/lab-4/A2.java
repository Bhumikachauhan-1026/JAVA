import java.util.Scanner;
public class A2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Num:");
        int Num=sc.nextInt();

        A2 ad= new A2();
        ad.odd_even(Num);
        sc.close();
    }  
    void odd_even(int Num){
        if (Num%2==0) {
            System.out.println("even");            
        }
        else{
            System.out.println("odd");
        }
        
    }

}
