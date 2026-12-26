// Interface A
interface A {
    int A_CONST = 10;
    void methodA();
}

// Interface A1 extends A
interface A1 extends A {
    int A1_CONST = 20;
    void methodA1();
}

// Interface A2 extends A
interface A2 extends A {
    int A2_CONST = 30;
    void methodA2();
}

// Interface A12 extends both A1 and A2
interface A12 extends A1, A2 {
    int A12_CONST = 40;
    void methodA12();
}

// Abstract class implementing A12 (partial implementation)
abstract class AbstractClass implements A12 {

    public void methodA() {
        System.out.println("Constant from A: " + A_CONST);
    }

    public void methodA1() {
        System.out.println("Constant from A1: " + A1_CONST);
    }
}

// Class B fully implements A12
class B extends AbstractClass {

    public void methodA2() {
        System.out.println("Constant from A2: " + A2_CONST);
    }

    public void methodA12() {
        System.out.println("Constant from A12: " + A12_CONST);
    }
}

// Main class
public class lab11{
    public static void main(String[] args) {
        B obj = new B();

        obj.methodA();    // from A
        obj.methodA1();   // from A1
        obj.methodA2();   // from A2
        obj.methodA12();  // from A12
    }
}