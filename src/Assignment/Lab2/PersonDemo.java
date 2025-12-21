package Assignment.Lab2;

class Person{
    String name;
    int age;

    void greet(){
        System.out.println("Hello, my name is "+name+" and I am "+age+" years old.");
    }
}

public class PersonDemo{
    public static void main(String[] args){
        Person p1=new Person();

        p1.name="Rohit";
        p1.age=20;

        p1.greet();
    }
}
