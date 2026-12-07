abstract class LeaveManagement {

    protected int employeeId;
    protected String employeeName;
    protected int leaveTaken;

    public LeaveManagement(int employeeId, String employeeName, int leaveTaken) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.leaveTaken = leaveTaken;
    }

    public abstract int calculateLeaveBalance();

    public void displayLeaveDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Leave Taken: " + leaveTaken);
        System.out.println("Remaining Leave Balance: "
                           + calculateLeaveBalance() + " days");
    }
}

class PermanentEmployee extends LeaveManagement {

    public PermanentEmployee(int employeeId, String employeeName, int leaveTaken) {
        super(employeeId, employeeName, leaveTaken);
    }

    @Override
    public int calculateLeaveBalance() {
        return 24 - leaveTaken;
    }

    @Override
    public void displayLeaveDetails() {
        System.out.println("\n--- Permanent Employee ---");
        super.displayLeaveDetails();
    }
}

class ContractEmployee extends LeaveManagement {

    public ContractEmployee(int employeeId, String employeeName, int leaveTaken) {
        super(employeeId, employeeName, leaveTaken);
    }

    @Override
    public int calculateLeaveBalance() {
        return 12 - leaveTaken;
    }

    @Override
    public void displayLeaveDetails() {
        System.out.println("\n--- Contract Employee ---");
        super.displayLeaveDetails();
    }
}

public class Main25 {

    public static void main(String[] args) {

        LeaveManagement permanent =
            new PermanentEmployee(101, "Arun", 5);

        LeaveManagement contract =
            new ContractEmployee(102, "Ravi", 3);

        permanent.displayLeaveDetails();
        contract.displayLeaveDetails();
    }
}
