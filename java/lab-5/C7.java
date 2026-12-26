 import java.util.Scanner;

 public class C7 {
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");

        int size=sc.nextInt();
        int [] arr=new int [size];
        for(int i=0;i<arr.length;i++){
        System.out.println("Enter arr["+i+"]:");
        arr[i] = sc.nextInt();
        }

        for(int i :arr){
            System.out.println(i+",");
        }

        C7 ad  = new C7();
        System.out.println("Enter n:");
        int n=sc.nextInt();
        ad.RotationArr(arr,n);
        System.out.println("rotated array by n");

        for(int i :arr){
            System.out.println(i+",");
        }
        sc.close();

    }
        int [] RotationArr(int[]arr,int n){
        int temp;
        for(int j=0;j<n;j++){
            temp=arr[0];
        for(int i=0;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }    
        arr[arr.length-1]=temp;
        }
        return arr;
    }


}
