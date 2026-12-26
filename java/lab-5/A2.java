import java.util.Scanner;

public class A2{
    public static void main(String[] args) {
        
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter size:");
         int size=sc.nextInt();

        int []arr=new int[size];
    
    for(int i=0;i<arr.length;i++){
        System.out.println("Enter arr["+i+"]:");
        arr[i] = sc.nextInt();
        }
        A2 ad=new A2();
        int Ans=ad.AvgArr(arr);
        System.out.println("Avg="+Ans);
        sc.close();
    }
    
    int AvgArr(int[]arr){
            int sum=0;
            for(int i=0;i<arr.length;i++){
                sum=sum+arr[i];

            }
            int Avg = sum/arr.length;
            return Avg;
        
    }
}

