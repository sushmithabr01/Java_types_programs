import java.util.Scanner;
class Payment {
    protected double amount;
    Payment(double amount) {
        this.amount = amount;
    }
    void processPayment() {
        System.out.println("Processing payment...");
    }
}
class UPIPayment extends Payment {
    private String upiId;
    UPIPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }
    @Override
    void processPayment() {
        System.out.println("UPI Payment Processing...");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount: Rs." + amount);
        System.out.println("UPI Payment Successful!");
    }
}
class CardPayment extends Payment {
    private String cardNumber;
    CardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }
    @Override
    void processPayment() {
        System.out.println("Card Payment Processing...");
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Card Payment Successful!");
    }
}
class NetBankingPayment extends Payment {
    private String bankName;
    private String accountNumber;
    NetBankingPayment(double amount, String bankName,
                      String accountNumber) {
        super(amount);
        this.bankName = bankName;
        this.accountNumber = accountNumber;
    }
    @Override
    void processPayment() {
        System.out.println("Net Banking Payment Processing...");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Net Banking Payment Successful!");
    }
}
public class Main20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter payment amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.println("\nSelect Payment Method:");
        System.out.println("1. UPI Payment");
        System.out.println("2. Card Payment");
        System.out.println("3. Net Banking Payment");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        Payment payment;
        switch (choice) {
            case 1:
                System.out.print("Enter UPI ID: ");
                String upiId = sc.nextLine();
                payment = new UPIPayment(amount, upiId);
                break;
            case 2:
                System.out.print("Enter Card Number: ");
                String cardNumber = sc.nextLine();
                payment = new CardPayment(amount, cardNumber);
                break;
            case 3:
                System.out.print("Enter Bank Name: ");
                String bankName = sc.nextLine();
                System.out.print("Enter Account Number: ");
                String accountNumber = sc.nextLine();
                payment = new NetBankingPayment(
                    amount, bankName, accountNumber
                );
                break;
            default:
                System.out.println("Invalid payment method!");
                sc.close();
                return;
        }
        System.out.println("\n----- Payment Confirmation -----");
        payment.processPayment();
        sc.close();
    }
}