interface Transport{
    void deliver();
}
abstract class Animal{
    String name;

    Animal(String name) {
        this.name = name;
    }
    abstract void identify();
}
class Tiger extends Animal{
    Tiger(String name) {
        super(name);
    }
    void identify() {
        System.out.println(name + "MY NAME IS TIGER");
    }
}
class Camel extends Animal implements Transport{
    Camel(String name){
        super(name);
    }
    void identify(){
        System.out.println(name + "MY NAME IS CAMEL");
    }
    public void deliver(){
        System.out.println(name + "CAMEL DELIVER...");
    }
}
class Deer extends Animal{
    Deer(String name){
        super(name);
    }
    void identify(){
        System.out.println(name + "MY NAME IS DEER");
    }
}
class Donkey extends Animal implements Transport{
    Donkey(String name){
        super(name);
    }
    void identify(){
        System.out.println(name +"MY NAME IS DONKEY" );
    }
    public void deliver(){
        System.out.println(name +"DONKEY DELIVER..." );
    }
}
public class lab11B {
    public static void main(String[] args) {
        Animal[] animals=new Animal[4];
        animals[0]=new Tiger("tiger : ");
        animals[1]=new Camel("camel : ");
        animals[2]=new Deer("deer : ");
        animals[3]=new Donkey("donkey : ");

        for(Animal a : animals){
            a.identify();

        if(a instanceof Transport){
            Transport t = (Transport) a;
            t.deliver();
        }
      }
   }
}
