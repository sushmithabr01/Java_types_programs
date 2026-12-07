interface PaymentGateway {
    void makePayment();
    void refundPayment();
}
class UPI implements PaymentGateway {
    private String upiId;
    private double amount;
    public UPI(String upiId, double amount) {
        this.upiId = upiId;
        this.amount = amount;
    }
    @Override
    public void makePayment() {
        System.out.println("\n--- UPI Payment ---");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("UPI Payment Successful!");
    }
    @Override
    public void refundPayment() {
        System.out.println("UPI Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}
class CreditCard implements PaymentGateway {
    private String cardHolder;
    private String cardNumber;
    private double amount;
    public CreditCard(String cardHolder, String cardNumber, double amount) {
        this.cardHolder = cardHolder;
        this.cardNumber = cardNumber;
        this.amount = amount;
    }
    @Override
    public void makePayment() {
        System.out.println("\n--- Credit Card Payment ---");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Credit Card Payment Successful!");
    }
    @Override
    public void refundPayment() {
        System.out.println("Credit Card Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}
class DebitCard implements PaymentGateway {
    private String cardHolder;
    private String bankName;
    private double amount;
    public DebitCard(String cardHolder, String bankName, double amount) {
        this.cardHolder = cardHolder;
        this.bankName = bankName;
        this.amount = amount;
    }
    @Override
    public void makePayment() {
        System.out.println("\n--- Debit Card Payment ---");
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Bank Name: " + bankName);
        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Debit Card Payment Successful!");
    }
    @Override
    public void refundPayment() {
        System.out.println("Debit Card Refund Successful!");
        System.out.println("Refund Amount: Rs." + amount);
    }
}
public class main23 {
    public static void main(String[] args) {
        PaymentGateway payment;
        payment = new UPI("arun@upi", 1500);
        payment.makePayment();
        payment.refundPayment();
        payment = new CreditCard(
            "Ravi", "XXXX-XXXX-XXXX-1234", 2500
        );
        payment.makePayment();
        payment.refundPayment();
        payment = new DebitCard(
            "Kumar", "SBI", 3000
        );
        payment.makePayment();
        payment.refundPayment();
    }
}

