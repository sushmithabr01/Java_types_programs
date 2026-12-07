class MobileRecharge {
    private String mobileNumber;
    private String operator;
    private double rechargeAmount;
    private int validity;
    MobileRecharge(String mobileNumber, String operator,
                   double rechargeAmount, int validity) {
        if (mobileNumber.matches("[6-9][0-9]{9}")) {
            this.mobileNumber = mobileNumber;
        } else {
            throw new IllegalArgumentException("Invalid mobile number!");
        }
        this.operator = operator;
        if (rechargeAmount > 0) {
            this.rechargeAmount = rechargeAmount;
        } else {
            throw new IllegalArgumentException("Invalid recharge amount!");
        }
        if (validity > 0) {
            this.validity = validity;
        } else {
            throw new IllegalArgumentException("Invalid validity!");
        }
    }
    void recharge(double amount) {
        if (amount > 0) {
            rechargeAmount = rechargeAmount + amount;

            System.out.println("Recharge Successful!");
            System.out.println("Recharge Amount: Rs." + amount);
        } else {
            System.out.println("Invalid recharge amount!");
        }
    }
    void displayDetails() {
        System.out.println("\n----- Recharge Details -----");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Operator: " + operator);
        System.out.println("Total Recharge Balance: Rs." + rechargeAmount);
        System.out.println("Validity: " + validity + " days");
    }
    public static void main(String[] args) {
        MobileRecharge user1 =
            new MobileRecharge("9876543210", "Jio", 299, 28);
        MobileRecharge user2 =
            new MobileRecharge("9123456780", "Airtel", 399, 56);
        user1.displayDetails();
        user1.recharge(100);
        user1.displayDetails();
        user2.displayDetails();
        user2.recharge(200);
        user2.displayDetails();
    }
}
