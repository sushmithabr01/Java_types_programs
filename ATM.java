class ATM {
    private int accountNumber;
    private int pin;
    private double balance;
    ATM(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }
    boolean verifyPIN(int enteredPIN) {
        return this.pin == enteredPIN;
    }
    void withdraw(int enteredPIN, double amount) {
        if (!verifyPIN(enteredPIN)) {
            System.out.println("Invalid PIN!");
        }
        else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        }
        else if (amount > balance) {
            System.out.println("Insufficient balance!");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Withdrawn Amount: Rs." + amount);
            System.out.println("Remaining Balance: Rs." + balance);
        }
    }
    void checkBalance(int enteredPIN) {
        if (verifyPIN(enteredPIN)) {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Available Balance: Rs." + balance);
        }
        else {
            System.out.println("Invalid PIN! Access Denied.");
        }
    }
    public static void main(String[] args) {
        ATM atm1 = new ATM(123456789, 1234, 10000);
        System.out.println("----- ATM Transaction -----");
        atm1.checkBalance(1234);
        atm1.withdraw(1234, 2000);
        atm1.withdraw(1111, 1000);
        atm1.withdraw(1234, -500);
        atm1.withdraw(1234, 15000);
        System.out.println("\n----- Final Balance -----");
        atm1.checkBalance(1234);
    }
}
