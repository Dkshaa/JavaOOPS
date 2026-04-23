package Day1;

class Pen{
    String color;
    String type;

    public void write(){
        System.out.println("writing");
    }
    public void printColor(){
        System.out.println(this.color);
    }
}
class Student{
    String name;
    int marks;

    //parameterized constructor
    Student(String name,int marks){
        this.name=name;
        this.marks=marks;
    }
    //copy constructor-->copies the 1st constructors object to s2
    Student(Student s2){
        this.name=s2.name;
        this.marks=s2.marks;
    }

    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.marks);
    }
}

public class OOPS {
    public static void main(String []args){
        Pen p1 = new Pen();
        p1.color="blue";
        p1.type="gel";

        Pen p2 = new Pen();
        p2.color="black";
        p1.printColor();
        p2.printColor();

        //parameterized constructor
        Student s1= new Student("diksha",90);
//        s1.name="diksha";
//        s1.marks=100;
        s1.printInfo();

        //copy constructor
        Student s2= new Student(s1);
        s2.printInfo();
    }
}
