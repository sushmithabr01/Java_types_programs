class Student {
    int studentId;
    String name;
    String department;
    int mark1, mark2, mark3;
    Student(int studentId, String name, String department,
            int mark1, int mark2, int mark3) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }
    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }
    double calculatePercentage() {
        return calculateTotal() / 3.0;
    }
    String calculateResult() {
        if (mark1 >= 35 && mark2 >= 35 && mark3 >= 35) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }
    void displayDetails() {
        System.out.println("\n----- Student Details -----");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Subject 1 Marks: " + mark1);
        System.out.println("Subject 2 Marks: " + mark2);
        System.out.println("Subject 3 Marks: " + mark3);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.println("Percentage: " + calculatePercentage() + "%");
        System.out.println("Result: " + calculateResult());
        System.out.println("----------------------------");
    }
    public static void main(String[] args) {
        Student s1 = new Student(101, "Rahul", "CSE", 85, 90, 80);
        Student s2 = new Student(102, "Priya", "ECE", 75, 65, 80);
        Student s3 = new Student(103, "Arun", "IT", 90, 25, 70);
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}
