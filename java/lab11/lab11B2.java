interface Car{
    void moveForward();
    void moveBackward();
    void moveLeft();
    void moveRight();
    void applyBreak();
}
abstract class AbstractCar implements Car{
    public void moveForward(){
        System.out.println("Car move forward");
    }
    public void moveBackward(){
        System.out.println("Car move backward");
    }
}
class Swift extends AbstractCar{
    public void moveLeft() {
        System.out.println("Swift turn left");
    }
    public void moveRight() {
        System.out.println("Swift turn right");
    }
    public void applyBreak() {
        System.out.println("Swift apply brakes");
    }
}
class Thar extends AbstractCar {
    public void moveLeft() {
        System.out.println("Thar turn left");
    }
    public void moveRight() {
        System.out.println("Thar turn right");
    }
    public void applyBreak() {
        System.out.println("Thar apply brakes");
    }
}
public class lab11B2{
    public static void main(String[] args) {
        Swift s = new Swift();
        Thar t = new Thar();

        System.out.println("  Swift  ");
        s.moveForward();
        s.moveBackward();
        s.moveLeft();
        s.moveRight();
        s.applyBreak();

        System.out.println("\n  Thar  ");
        t.moveForward();
        t.moveBackward();
        t.moveLeft();
        t.moveRight();
        t.applyBreak();
    }
}
