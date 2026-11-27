class Student{
    String name;
    Student(){
        name = "Unknown";
    }
    Student(String n){
        name = n;
    }
    void display(){
        System.out.println(name);
    }
}
public class Constructors_inJava {
    public static void main(String[] args){
        Student s1 = new Student();
        Student s2 = new Student("Anik");
        s1.display();
        s2.display();
    }
}