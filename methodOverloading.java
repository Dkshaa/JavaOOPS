package Day1;
class Employee{
    String name;
    int id;

    public void displayInfo(String name){
        System.out.println(name);
    }
    public void displayInfo(int id){
        System.out.println(id);
    }
    public void displayInfo(String name,int id){
        System.out.println(name+id);
    }

}

public class methodOverloading {
    public static void main(String[]arg){
        Employee e =new Employee();

    }
}
