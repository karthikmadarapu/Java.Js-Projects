package polymorphism;

public class CreditCardPayment extends Payment {
    String cardNumber;

    public CreditCardPayment(double amount, String cardNumber){
        super(amount);
        this.cardNumber = cardNumber;
    }



    @Override
    void processPayment() {

        System.out.println("Processing Amount: " + amount + " via Credit Card: " + cardNumber + " ");

    }
}
