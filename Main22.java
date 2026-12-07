abstract class Attendance {

    protected String employeeName;
    protected String employeeId;

    Attendance(String employeeName, String employeeId) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
    }

    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee ID: " + employeeId);
        System.out.printf("Working Hours: %.2f hours%n",
                          calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {

    private double loginTime;
    private double logoutTime;
    private double breakHours;

    OfficeAttendance(String name, String id,
                     double loginTime, double logoutTime,
                     double breakHours) {
        super(name, id);
        this.loginTime = loginTime;
        this.logoutTime = logoutTime;
        this.breakHours = breakHours;
    }

    @Override
    double calculateWorkingHours() {
        return (logoutTime - loginTime) - breakHours;
    }

    @Override
    void displayAttendance() {
        System.out.println("\n--- Office Attendance Report ---");
        super.displayAttendance();
        System.out.println("Attendance Type: Office");
    }
}

class RemoteAttendance extends Attendance {

    private double totalHours;
    private double meetingHours;

    RemoteAttendance(String name, String id,
                     double totalHours, double meetingHours) {
        super(name, id);
        this.totalHours = totalHours;
        this.meetingHours = meetingHours;
    }

    @Override
    double calculateWorkingHours() {
        return totalHours;
    }

    @Override
    void displayAttendance() {
        System.out.println("\n--- Remote Attendance Report ---");
        super.displayAttendance();
        System.out.println("Meeting Hours: " + meetingHours);
        System.out.println("Attendance Type: Remote");
    }
}

public class Main22 {

    public static void main(String[] args) {

        Attendance office = new OfficeAttendance(
            "Arun", "EMP101", 9.0, 18.0, 1.0
        );

        Attendance remote = new RemoteAttendance(
            "Ravi", "EMP102", 8.0, 2.0
        );

        office.displayAttendance();
        remote.displayAttendance();
    }
}

