package polymorphism;

public class Poly2  extends Poly1{
    String name;
    int age;

    public Poly2(String name, int age) {
        super(name, age);
        this.name = name;
        this.age = age;
    }



    public void intro(String name , int age){
        System.out.println("I am Poly2");
        System.out.println("My name is " + name);
        System.out.println("My age is " + age);
    }


    @Override
    public void role(){
        System.out.println("I am a Poly2 the CO manager");
    }
}
