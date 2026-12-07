class DigitalWallet {
    private int userId;
    private String username;
    private double walletBalance;
    public DigitalWallet(int userId, String username, double walletBalance) {
        this.userId = userId;
        this.username = username;
        if (walletBalance >= 0) {
            this.walletBalance = walletBalance;
        } else {
            this.walletBalance = 0;
        }
    }
    public int getUserId() {
        return userId;
    }
    public String getUsername() {
        return username;
    }
    public double getWalletBalance() {
        return walletBalance;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public void addMoney(double amount) {
        if (amount > 0) {
            walletBalance += amount;
            System.out.println("Money added successfully!");
            System.out.println("Added Amount: " + amount);
        } else {
            System.out.println("Invalid amount! Enter a positive amount.");
        }
    }
    public void makePayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount!");
        } else if (amount > walletBalance) {
            System.out.println("Insufficient wallet balance!");
        } else {
            walletBalance -= amount;
            System.out.println("Payment successful!");
            System.out.println("Paid Amount: " + amount);
        }
    }
    public void displayWallet() {
        System.out.println("\n--- Wallet Details ---");
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);
        System.out.println("Wallet Balance: " + walletBalance);
    }
}
public class Main {
    public static void main(String[] args) {
        DigitalWallet wallet = new DigitalWallet(101, "Sushmitha", 2000);
        wallet.displayWallet();
        System.out.println("\n--- Adding Money ---");
        wallet.addMoney(1000);
        System.out.println("\n--- Making Payment ---");
        wallet.makePayment(500);
        System.out.println("\n--- Final Wallet Balance ---");
        wallet.displayWallet();
        wallet.addMoney(-200);
        wallet.makePayment(5000);
    }
}
