package polymorphism;

public class Main {

    public static void main(String[] args) {

        Poly1 p1 = new Poly2("karty", 26);

        p1.role();
        p1.intro("karty", 26);



        // Payment Processing Objects

        CreditCardPayment  payment_1 = new CreditCardPayment(1000, "1234-5678-9012-3456");

        payment_1.processPayment();

        // Which is an instance of Polymorphism
        Payment payment_2 = new CreditCardPayment(500, "1234-5678-9012-3476") ;

        payment_2.processPayment();






    }
}
