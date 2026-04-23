package Day1;
//interface shows only the needed things
interface Animal1{
    public void walk(); //just defining
}
interface Carnivorve{

}
class Tiger implements Animal1,Carnivorve{ //multiple inheritance
    public void walk(){ //mathi define matra vacha,you need to implement here as well
        System.out.println("walks on 4 legs");

    }
}
public class InterfaceAbstraction {
    public static void main(String []args){
        Tiger t =new Tiger();
        t.walk();
    }
}
