package Day1;



class Shape1{
    public void displayArea(){
        System.out.println("Displays area");
    }
}
class Tri extends Shape1{
    public void displayArea(int l,int h){
        System.out.println((0.5)*l*h);
    }
}
class Circle extends Shape1{
    public void displayArea(int r) {
        System.out.println((3.14)*r*r);
    }
}
public class Hierarchical {
    public static void main(String [] arg){
        Tri t =new Tri();
        t.displayArea(3,4);



    }
}
