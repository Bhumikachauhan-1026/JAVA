public class primitive{
    public static void main(String[] args){
        int i=Integer.parseInt(args[0]);
        int j=Integer.parseInt(args[1]);
        System.out.println("a"+i);
        System.out.println("b"+j);

        float s=Float.parseFloat(args[2]);
        float r=Float.parseFloat(args[3]);
        System.out.println("c"+s);
        System.out.println("d"+r);

        double l=Double.parseDouble(args[4]);
        double t=Double.parseDouble(args[5]);
        System.out.println("e"+l);
        System.out.println("f"+t);
    }
}