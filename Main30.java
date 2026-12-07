abstract class Insurance {
    private int policyId;
    private String holderName;
    protected double insuredAmount;

    Insurance(int policyId, String holderName, double insuredAmount) {
        this.policyId = policyId;
        this.holderName = holderName;
        this.insuredAmount = insuredAmount;
    }

    public int getPolicyId() {
        return policyId;
    }

    public String getHolderName() {
        return holderName;
    }

    abstract double calculatePremium();

    void displayReport() {
        System.out.println("\n--- Insurance Report ---");
        System.out.println("Policy ID: " + policyId);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Insured Amount: Rs." + insuredAmount);
        System.out.println("Premium: Rs." + calculatePremium());
    }
}

class CarInsurance extends Insurance {
    CarInsurance(int id, String name, double amount) {
        super(id, name, amount);
    }

    @Override
    double calculatePremium() {
        return insuredAmount * 0.05;
    }
}

class BikeInsurance extends Insurance {
    BikeInsurance(int id, String name, double amount) {
        super(id, name, amount);
    }

    @Override
    double calculatePremium() {
        return insuredAmount * 0.03;
    }
}

class HealthInsurance extends Insurance {
    HealthInsurance(int id, String name, double amount) {
        super(id, name, amount);
    }

    @Override
    double calculatePremium() {
        return insuredAmount * 0.08;
    }
}

public class Main30 {
    public static void main(String[] args) {

        Insurance insurance;

        insurance = new CarInsurance(101, "Arun", 500000);
        insurance.displayReport();

        insurance = new BikeInsurance(102, "Ravi", 200000);
        insurance.displayReport();

        insurance = new HealthInsurance(103, "Kumar", 1000000);
        insurance.displayReport();
    }
}
