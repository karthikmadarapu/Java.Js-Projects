package polymorphism;

abstract class Payment {
    double amount;    //Variable defining amount

    //Constructor
    public Payment(double amount){
        this.amount = amount;
    }

    // Method which can be used by subclasses to print the receipt
    void receipt(){
        System.out.println("Payment Receipt: " + amount);
    }

    // It is implemented by subclasses
    abstract void processPayment();


}
