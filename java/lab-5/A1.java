import java.util.Scanner;

public class A1 {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter size:");
         int size=sc.nextInt();

        int []arr=new int[size];
          
        for(int i=0;i<arr.length;i++){
        System.out.println("Enter arr["+i+"]:");
        arr[i] = sc.nextInt();
        }
        A1 ad=new A1();
        int Ans=ad.SumArr(arr);
        System.out.println("sum="+Ans);
        sc.close();
        }
    
    int SumArr(int[]arr){
            int sum=0;
            for(int i=0;i<arr.length;i++){
                sum=sum+arr[i];
            }
            return sum;
        
    }
}
