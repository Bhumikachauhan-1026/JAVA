class OddNumbers implements Runnable {
    public void run() {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println("Odd Thread: " + i);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        }
    }
}
 
class EvenNumbers implements Runnable{
    public void run(){
        for (int i = 1; i <=20; i++) {
            if (i%2==0) {
                System.out.println("Even Thread: " +i);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        }
    }
}

public class A3 {
    public static void main(String[] args) {
        Thread t1 = new Thread(new OddNumbers());
        Thread t2 = new Thread(new EvenNumbers());

        t1.start(); 
        t2.start(); 
    }
}
