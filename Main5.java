class Account {

    protected int accountNumber;
    protected String holderName;
    protected double balance;

    public Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public double calculateAmount() {
        return 0;
    }

    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: Rs." + balance);
    }
}

class SavingsAccount extends Account {

    public SavingsAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public double calculateAmount() {
        return balance * 0.04;
    }
    @Override
    public void displayDetails() {
        System.out.println("\n--- Savings Account ---");
        super.displayDetails();
        System.out.println("Interest (4%): Rs." + calculateAmount());
        System.out.println("Total Balance: Rs." + (balance + calculateAmount()));
    }
}

class CurrentAccount extends Account {
    public CurrentAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public double calculateAmount() {
        return balance * 0.02;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- Current Account ---");
        super.displayDetails();
        System.out.println("Service Charge (2%): Rs." + calculateAmount());
        System.out.println("Balance After Charge: Rs." + (balance - calculateAmount()));
    }
}

class FixedDepositAccount extends Account {

    public FixedDepositAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public double calculateAmount() {
        return balance * 0.07;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- Fixed Deposit Account ---");
        super.displayDetails();
        System.out.println("Interest (7%): Rs." + calculateAmount());
        System.out.println("Maturity Amount: Rs." + (balance + calculateAmount()));
    }
}

public class Main5 {

    public static void main(String[] args) {

        SavingsAccount savings = new SavingsAccount(
            101, "Arun", 50000
        );
        CurrentAccount current = new CurrentAccount(
            102, "Ravi", 80000
        );
        FixedDepositAccount fixed = new FixedDepositAccount(
            103, "Kumar", 100000
        );
        savings.displayDetails();
        current.displayDetails();
        fixed.displayDetails();
    }
}

