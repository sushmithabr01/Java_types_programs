class EmployeeBonus {
    public double calculateBonus(double salary, int performanceRating) {

        if (performanceRating >= 5) {
            return salary * 0.20;
        } else if (performanceRating >= 3) {
            return salary * 0.10;
        } else {
            return salary * 0.05;
        }
    }

    public double calculateBonus(double salary, int yearsOfExperience, boolean experience) {

        if (yearsOfExperience >= 10) {
            return salary * 0.20;
        } else if (yearsOfExperience >= 5) {
            return salary * 0.15;
        } else {
            return salary * 0.05;
        }
    }

    public double calculateBonus(double salary, int performanceRating,
                                 int yearsOfExperience) {

        double bonusPercentage;

        if (performanceRating >= 5) {
            bonusPercentage = 0.20;
        } else if (performanceRating >= 3) {
            bonusPercentage = 0.10;
        } else {
            bonusPercentage = 0.05;
        }

        if (yearsOfExperience >= 10) {
            bonusPercentage += 0.05;
        } else if (yearsOfExperience >= 5) {
            bonusPercentage += 0.02;
        }

        return salary * bonusPercentage;
    }
}

public class Main8 {

    public static void main(String[] args) {
        EmployeeBonus employee = new EmployeeBonus();

        double salary = 50000;
        double bonus1 = employee.calculateBonus(salary, 5);
        double bonus2 = employee.calculateBonus(salary, 6, true);
        double bonus3 = employee.calculateBonus(salary, 5, 10);

        System.out.println("--- Employee Bonus Details ---");
        System.out.println("Employee Salary: Rs." + salary);
        System.out.println("Bonus based on Performance: Rs." + bonus1);
        System.out.println("Bonus based on Experience: Rs." + bonus2);
        System.out.println("Bonus based on Performance and Experience: Rs." + bonus3);
    }
}

