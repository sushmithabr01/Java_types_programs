class Employee {
    int employeeId;
    String name;
    double basicSalary;
    String department;
    Employee(int employeeId, String name, double basicSalary,
             String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
        this.department = department;
    }
    double calculateHRA() {
        return basicSalary * 0.20;
    }
    double calculateDA() {
        return basicSalary * 0.10;
    }
    double calculateGrossSalary() {
        return basicSalary + calculateHRA() + calculateDA();
    }
    double calculateDeductions() {
        return calculateGrossSalary() * 0.05;
    }
    double calculateNetSalary() {
        return calculateGrossSalary() - calculateDeductions();
    }
    void displaySalaryReport() {
        System.out.println("\n===== Employee Salary Report =====");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: Rs." + basicSalary);
        System.out.println("HRA: Rs." + calculateHRA());
        System.out.println("DA: Rs." + calculateDA());
        System.out.println("Gross Salary: Rs." + calculateGrossSalary());
        System.out.println("Deductions: Rs." + calculateDeductions());
        System.out.println("Net Salary: Rs." + calculateNetSalary());
        System.out.println("==================================");
    }
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Rahul", 30000, "IT");
        Employee e2 = new Employee(102, "Priya", 40000, "HR");
        Employee e3 = new Employee(103, "Arun", 50000, "Finance");
        e1.displaySalaryReport();
        e2.displaySalaryReport();
        e3.displaySalaryReport();
    }
}
