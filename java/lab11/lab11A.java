interface A{
    int A_CONST = 10;
    void methodA();
}
interface A1 extends A {
    int A1_CONST = 20;
    void methodA1();
}
interface A2 extends A {
    int A2_CONST = 30;
    void methodA2();
}
interface A12 extends A1, A2 {
    int A12_CONST = 40;
    void methodA12();
}
abstract class AbstractClass implements A12 {
    public void methodA() {
        System.out.println("Constant from A: " + A_CONST);
    }
    public void methodA1(){
        System.out.println("Constant from A1:"+ A1_CONST);
    }
}
class B extends AbstractClass{
    public void methodA2(){
        System.out.println("Constant from A2:"+ A2_CONST);
    }
    public void methodA12(){
        System.out.println("Constant from A12:"+ A12_CONST);
    }
}
public class lab11A {
    public static void main(String[]args){
        B obj = new B();

        obj.methodA();    
        obj.methodA1();   
        obj.methodA2();   
        obj.methodA12(); 
    }
}
