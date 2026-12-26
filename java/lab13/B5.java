import java.util.Random;
class SquareThread extends Thread {
    int number;
    SquareThread(int number) {
        this.number = number;
    }
    public void run() {
        System.out.println("Square of " + number + " is: " + (number * number));
    }
}

class CubeThread extends Thread{
    int number;
    CubeThread(int number) {
        this.number = number;
    }
    public void run() {
        System.out.println("Cube of " + number + " is: " + (number * number * number));
    }
}

class NumberGenerator extends Thread {
    public void run(){
        Random rand = new Random();
        for (int i = 0; i < 10; i++) {
            int num = rand.nextInt(100); 
            System.out.println("\nGenerated Number: " + num);
            if (num % 2 == 0) {
                new SquareThread(num).start();
            } 
            else {
                new CubeThread(num).start();
            }
            try {
                Thread.sleep(1000);
            } 
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}


public class B5 {
    public static void main(String[] args) {
        NumberGenerator t1 = new NumberGenerator();
        t1.start();
    }
}
