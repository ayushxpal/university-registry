// 1. Abstract Parent Class (The Archetype/Contract)
abstract class PaymentMethod {
    protected double amount;

    // Abstract method (No body! No curly braces. It ends with a semicolon.)
    public abstract void pay(double amount);
}

// 2. Concrete Subclass (Fulfills the contract for Credit Card)
class CreditCardPayment extends PaymentMethod {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    // Must override the abstract method or this class won't compile!
    @Override
    public void pay(double amount) {
        System.out.println("Processing Credit Card Payment of Rs. " + amount);
        System.out.println("Using Card: " + cardNumber);
        System.out.println("Payment Successful!\n");
    }
}

// 3. Concrete Subclass (Fulfills the contract for UPI)
class UPIPayment extends PaymentMethod {
    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Processing UPI Payment of Rs. " + amount);
        System.out.println("Sending request to UPI ID: " + upiId);
        System.out.println("Payment Successful!\n");
    }
}

public class AbstractionDemo {
    public static void main(String[] args) {
        // Line below is commented out because it will fail to compile. 
        // Java blocks instantiation of abstract classes:
        // PaymentMethod pm = new PaymentMethod(); // ERROR!

        // We can create concrete child objects:
        PaymentMethod card = new CreditCardPayment("1234-5678-9012");
        PaymentMethod upi = new UPIPayment("alex@oksbi");

        System.out.println("--- Payment Executions ---");
        card.pay(1500.0);
        upi.pay(500.0);
    }
}
