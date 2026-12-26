import java.util.Scanner;
class Student{
    String name;
    int roll_no;
    double SPI;
    String course;
   
    void Setter(String n,int r,double s,String c){
        name=n;
        roll_no=r;
        SPI=s;
        course=c;
    }
    void getter(){
        System.out.println(name+":"+roll_no+":"+SPI+":"+course);
    }
}
public class A1i {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    
    Student S1=new Student();
    Student S2=new Student();
    Student S3=new Student();
    S1.Setter("bhumika", 346, 7, "btech");
    S1.getter();
    
    S2.Setter("bansi", 340, 8, "btech");
    S2.getter();

    S3.Setter("hetavi", 301, 8, "btech");
    S3.getter();

        sc.close();
    }
    
}
