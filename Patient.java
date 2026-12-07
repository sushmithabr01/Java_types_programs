class Patient {
    private int patientId;
    private String name;
    private int age;
    private String disease;
    private double consultationFee;
    Patient(int patientId, String name, int age,
            String disease, double consultationFee) {
        this.patientId = patientId;
        this.name = name;
        setAge(age);
        this.disease = disease;
        setConsultationFee(consultationFee);
    }
    public int getPatientId() {
        return patientId;
    }
    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        if (age > 0 && age <= 120) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Invalid patient age!");
        }
    }
    public String getDisease() {
        return disease;
    }
    public void setDisease(String disease) {
        this.disease = disease;
    }
    public double getConsultationFee() {
        return consultationFee;
    }
    public void setConsultationFee(double consultationFee) {
        if (consultationFee > 0) {
            this.consultationFee = consultationFee;
        } else {
            throw new IllegalArgumentException("Invalid consultation fee!");
        }
    }
    void displayPatientInfo() {
        System.out.println("\n===== Patient Details =====");
        System.out.println("Patient ID: " + getPatientId());
        System.out.println("Patient Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Disease: " + getDisease());
        System.out.println("Consultation Fee: Rs." + getConsultationFee());
        System.out.println("===========================");
    }
    public static void main(String[] args) {
        Patient p1 = new Patient(101, "Rahul", 25,
                                 "Fever", 500);
        Patient p2 = new Patient(102, "Priya", 30,
                                 "Diabetes", 800);
        Patient p3 = new Patient(103, "Arun", 45,
                                 "Blood Pressure", 600);
        p1.displayPatientInfo();
        p2.displayPatientInfo();
        p3.displayPatientInfo();
        p1.setAge(26);
        p1.setConsultationFee(700);
        System.out.println("\nAfter Updating Patient Details:");
        p1.displayPatientInfo();
    }
}
