package c08_oop;

public class Person {

//    Atributos
    String name;
    int age;

//    Constructor
    public Person(String name, int age) {
        this.name  = name;
        this.age = age;
    }

    //    Metodos
    public void sayHello() {
        System.out.println("Hello my name is " + name + " and I am " + age + " years old");
    }
}
