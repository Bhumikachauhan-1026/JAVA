 import java.util.Scanner;

 public class A3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");
        int size=sc.nextInt();

        int []arr=new int[size];

        for(int i=0;i<arr.length;i++){
        System.out.println("Enter arr["+i+"]:");
        arr[i] = sc.nextInt();
        }

        A3 ad=new A3();
        ad.ReverseArray(arr);
        sc.close();
    }
    void ReverseArray(int[]arr){
        for(int i=(arr.length)-1;i>=0;i--){
            System.out.println("arr["+i+"]:"+arr[i]);
        }
        }
    }
     
        

