class Course {

    protected int courseId;
    protected String courseName;
    protected double courseFee;

    public Course(int courseId, String courseName, double courseFee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    public double calculateFinalFee() {
        return courseFee;
    }

    public void displayCourse() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Fee: Rs." + courseFee);
    }
}

class OnlineCourse extends Course {

    private String platformName;
    private int duration;

    public OnlineCourse(int courseId, String courseName,
                        double courseFee, String platformName, int duration) {

        super(courseId, courseName, courseFee);
        this.platformName = platformName;
        this.duration = duration;
    }

    public double calculateFinalFee() {
        return courseFee - (courseFee * 0.10);
    }

    public void displayCourse() {
        System.out.println("\n--- Online Course Details ---");
        super.displayCourse();
        System.out.println("Platform Name: " + platformName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Final Fee: Rs." + calculateFinalFee());
    }
}

class OfflineCourse extends Course {

    private String classroomLocation;
    private String batchTiming;

    public OfflineCourse(int courseId, String courseName,
                         double courseFee, String classroomLocation,
                         String batchTiming) {

        super(courseId, courseName, courseFee);
        this.classroomLocation = classroomLocation;
        this.batchTiming = batchTiming;
    }

    @Override
    public double calculateFinalFee() {
        return courseFee + (courseFee * 0.15);
    }

    @Override
    public void displayCourse() {
        System.out.println("\n--- Offline Course Details ---");
        super.displayCourse();
        System.out.println("Classroom Location: " + classroomLocation);
        System.out.println("Batch Timing: " + batchTiming);
        System.out.println("Final Fee: Rs." + calculateFinalFee());
    }
}

public class Main4 {

    public static void main(String[] args) {

        OnlineCourse online = new OnlineCourse(
            101, "Java Programming", 10000, "Udemy", 3
        );
        OfflineCourse offline = new OfflineCourse(
            102, "Python Programming", 12000,
            "Hyderabad", "10 AM - 12 PM"
        );
        online.displayCourse();
        offline.displayCourse();
    }
}

