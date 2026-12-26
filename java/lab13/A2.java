class GoodMorning implements Runnable {
    public void run() {
        try {
            while (true) {
                System.out.println("Good Morning");
                Thread.sleep(1000); 
            }
        } catch (InterruptedException e) {
            System.out.println("GoodMorning thread interrupted");
        }
    }
}

class GoodAfternoon implements Runnable {
    public void run() {
        try {
            while (true) {
                System.out.println("Good Afternoon");
                Thread.sleep(3000); 
            }
        } catch (InterruptedException e) {
            System.out.println("GoodAfternoon thread interrupted");
        }
    }
}

public class A2 {
    public static void main(String[] args) {
        GoodMorning gm = new GoodMorning();
        GoodAfternoon ga = new GoodAfternoon();

        Thread t1 = new Thread(gm);
        Thread t2 = new Thread(ga);

        t1.start();
        t2.start();

    }

}
