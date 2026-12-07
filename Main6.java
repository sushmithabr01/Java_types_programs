class DeliveryEmployee {

    protected int employeeId;
    protected String name;
    protected double baseSalary;

    public DeliveryEmployee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }
    public void displaySalaryReport() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Base Salary: Rs." + baseSalary);
    }
}

class FullTimeDeliveryEmployee extends DeliveryEmployee {

    private double allowance;

    public FullTimeDeliveryEmployee(int employeeId, String name,
                                    double baseSalary, double allowance) {
        super(employeeId, name, baseSalary);
        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + allowance;
    }

    @Override
    public void displaySalaryReport() {
        System.out.println("\n--- Full-Time Employee Report ---");
        super.displaySalaryReport();
        System.out.println("Fixed Allowance: Rs." + allowance);
        System.out.println("Final Salary: Rs." + calculateSalary());
    }
}

class PartTimeDeliveryEmployee extends DeliveryEmployee {

    private int deliveriesCompleted;
    private double paymentPerDelivery;

    public PartTimeDeliveryEmployee(int employeeId, String name,
                                    double baseSalary, int deliveriesCompleted,
                                    double paymentPerDelivery) {
        super(employeeId, name, baseSalary);
        this.deliveriesCompleted = deliveriesCompleted;
        this.paymentPerDelivery = paymentPerDelivery;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (deliveriesCompleted * paymentPerDelivery);
    }

    @Override
    public void displaySalaryReport() {
        System.out.println("\n--- Part-Time Employee Report ---");
        super.displaySalaryReport();
        System.out.println("Deliveries Completed: " + deliveriesCompleted);
        System.out.println("Payment Per Delivery: Rs." + paymentPerDelivery);
        System.out.println("Final Salary: Rs." + calculateSalary());
    }
}

public class Main6 {

    public static void main(String[] args) {

        FullTimeDeliveryEmployee fullTime =
            new FullTimeDeliveryEmployee(101, "Arun", 20000, 5000);

        PartTimeDeliveryEmployee partTime =
            new PartTimeDeliveryEmployee(102, "Ravi", 5000, 100, 50);

        fullTime.displaySalaryReport();

        partTime.displaySalaryReport();
    }
}

