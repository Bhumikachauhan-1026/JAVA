class RunThB implements Runnable{
    Thread t;
    RunThB(){
        t=new Thread(this);
        t.start();
    }
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("child Thread : "+i);
            try{
                Thread.sleep(1000);
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
        System.out.println("child Thread ends!");
    }
}
public class A1{
    public static void main(String[] args) {
        new RunThB();
        for(int i=0;i<5;i++){
            System.out.println("parent Thread : "+i);
            try{
                Thread.sleep(1000);
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
        System.out.println("parent Thread ends!");
    }
}

