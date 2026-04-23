package Day1;
//abstraction(just exists)

abstract class Animal{
    abstract void walk();
        public void eat(){
        System.out.println("animal can eat");
    }

}
class Horse extends Animal{
    public void walk(){
        System.out.println("walks on 4 legs");
    }
}
class Chicken extends Animal{
    public void walk(){
        System.out.println("walks on 2 legs");
    }
}
public class Abstraction{
    public static void main (String[] args){
        Horse h = new Horse();
        h.walk();
        h.eat();

    }
}
