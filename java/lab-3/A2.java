import java.util.Scanner;
 public class A2{
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         String str="continue";
         while(true){
            if(str.equals("exit")){
                break;
            }
            else{ 
                System.out.println("Enter int X :");
                int X  = sc.nextInt();

                System.out.println("Enter int Y :");
                int Y  = sc.nextInt();

                System.out.println("Enter Operator (+ , - , * , / , %)");
                char Operator = sc.next().charAt(0);

                switch (Operator) {
                    case '+' :
                        System.out.println("answer :"+(X+Y));
                        break;
                    case '-' : 
                        System.out.println("answer :"+(X-Y));
                        break;
                    case '*' : 
                        System.out.println("answer :"+(X*Y));
                        break;
                    case '/' :   
                        System.out.println("answer :"+(X/Y));
                        break; 
                    case '%' :   
                        System.out.println("answer :"+(X%Y));
                        break; 

                    default:
                        break;
                    }
         } 
         System.out.println("If you want to continue than enter continue else to exit");
         str=sc.next();
           }
           sc.close();
        
        }
}
