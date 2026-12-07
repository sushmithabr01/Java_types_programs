class Employee {
    protected int employeeId;
    protected String name;
    protected String department;
    public Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }
    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
    public double calculateSalary() {
        return 0;
    }
}
class TeachingStaff extends Employee {
    private String subject;
    private int teachingHours;
    public TeachingStaff(int employeeId, String name, String department,
                         String subject, int teachingHours) {
        super(employeeId, name, department);
        this.subject = subject;
        this.teachingHours = teachingHours;
    }
    @Override
    public double calculateSalary() {
        return teachingHours * 500;
    }
    @Override
    public void displayDetails() {
        System.out.println("\n--- Teaching Staff Details ---");
        super.displayDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}
class NonTeachingStaff extends Employee {
    private String jobRole;
    private int workingHours;
    public NonTeachingStaff(int employeeId, String name, String department,
                            String jobRole, int workingHours) {
        super(employeeId, name, department);
        this.jobRole = jobRole;
        this.workingHours = workingHours;
    }
    @Override
    public double calculateSalary() {
        return workingHours * 300;
    }
    @Override
    public void displayDetails() {
        System.out.println("\n--- Non-Teaching Staff Details ---");
        super.displayDetails();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}
public class Main1 {
    public static void main(String[] args) {
        TeachingStaff teacher = new TeachingStaff(
            101, "Arun", "Computer Science", "Java", 40
        );
        NonTeachingStaff staff = new NonTeachingStaff(
            102, "Ravi", "Administration", "Clerk", 40
        );
        teacher.displayDetails();
        staff.displayDetails();
    }
}
