class BankAccount {
    int accountNumber;
    String accountHolderName;
    double balance;
    BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } 
        else if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        } 
        else {
            System.out.println("Insufficient balance!");
        }
    }
    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: " + balance);
        System.out.println("--------------------------");
    }
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount(101, "Rahul", 5000);
        BankAccount acc2 = new BankAccount(102, "Priya", 10000);
        System.out.println("Account 1 Details:");
        acc1.displayBalance();
        acc1.deposit(2000);
        acc1.withdraw(1500);
        acc1.displayBalance();
        System.out.println("Account 2 Details:");
        acc2.displayBalance();
        acc2.deposit(3000);
        acc2.withdraw(15000);
        acc2.displayBalance();
    }
}
