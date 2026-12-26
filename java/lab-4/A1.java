import java.util.Scanner;

public class A1{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter:m1,m2,m3,m4,m5");

        float m1=sc.nextFloat();

        float m2=sc.nextFloat();

        float m3=sc.nextFloat();
                               
        float m4=sc.nextFloat();
                                
        float m5=sc.nextFloat();

        float Percentage=sc.nextFloat();

        Percentage=((m1+m2+m3+m4+m5)/500)*100;

        A1 ad = new A1();
        ad.getdivison(Percentage);
        sc.close();
    }
   
    void getdivison(float Percentage){
        
        if (Percentage>60) {
            System.out.println("First division");            
        }
        else if (Percentage>50 && Percentage<59) {
            System.out.println("Second division");            
        }
        else if (Percentage>40 && Percentage<49) {
            System.out.println("Third division");            
        }
        else{
            System.out.println("Fail");
        }
        
    }
  
}
