package polymorphism;

public abstract class Poly1 {
    String name;
    int age;


    public Poly1(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void intro(String name , int age){
        System.out.println("I am Poly1");
        System.out.println("My name is " + name);
        System.out.println("My age is " + age);
    }

    public void role(){
        System.out.println("I am a Poly1 the Store manager");
    }
}
