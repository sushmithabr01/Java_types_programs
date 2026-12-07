import java.util.ArrayList;

class Person {

    private int id;
    private String name;
    private int age;

    Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

class Doctor extends Person {

    private String specialization;

    Doctor(int id, String name, int age, String specialization) {
        super(id, name, age);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }
}

class Patient extends Person {

    private String disease;

    Patient(int id, String name, int age, String disease) {
        super(id, name, age);
        this.disease = disease;
    }

    public String getDisease() {
        return disease;
    }
}

class Appointment {

    private Doctor doctor;
    private Patient patient;
    private String appointmentDate;
    private String timeSlot;
    private double consultationFee;

    Appointment(Doctor doctor, Patient patient,
                String appointmentDate, String timeSlot,
                double consultationFee) {

        this.doctor = doctor;
        this.patient = patient;
        this.appointmentDate = appointmentDate;
        this.timeSlot = timeSlot;
        this.consultationFee = consultationFee;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void displayAppointment() {

        System.out.println("\n--- Appointment Details ---");

        System.out.println("Doctor ID: " + doctor.getId());
        System.out.println("Doctor Name: " + doctor.getName());
        System.out.println("Specialization: " +
                           doctor.getSpecialization());

        System.out.println("Patient ID: " + patient.getId());
        System.out.println("Patient Name: " + patient.getName());
        System.out.println("Patient Age: " + patient.getAge());
        System.out.println("Disease: " + patient.getDisease());

        System.out.println("Appointment Date: " + appointmentDate);
        System.out.println("Time Slot: " + timeSlot);
        System.out.println("Consultation Fee: Rs." + consultationFee);
    }
}

class Hospital {

    private ArrayList<Appointment> appointments =
        new ArrayList<>();

    public void bookAppointment(Doctor doctor, Patient patient,
                                String date, String time,
                                double fee) {

        if (fee <= 0) {
            System.out.println("Invalid consultation fee!");
            return;
        }
        for (Appointment appointment : appointments) {

            if (appointment.getDoctor().getId() == doctor.getId()
                && appointment.getAppointmentDate().equals(date)
                && appointment.getTimeSlot().equals(time)) {

                System.out.println(
                    "Appointment slot is already booked!"
                );
                return;
            }
        }

        Appointment appointment = new Appointment(
            doctor, patient, date, time, fee
        );

        appointments.add(appointment);

        System.out.println("Appointment booked successfully!");

        appointment.displayAppointment();
    }

    public void displayAllAppointments() {

        System.out.println("\n=== All Hospital Appointments ===");

        if (appointments.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }

        for (Appointment appointment : appointments) {
            appointment.displayAppointment();
        }
    }
}

public class Main28 {

    public static void main(String[] args) {

        Doctor d1 = new Doctor(
            101, "Dr. Arun", 40, "Cardiologist"
        );

        Doctor d2 = new Doctor(
            102, "Dr. Priya", 35, "Dermatologist"
        );

        Patient p1 = new Patient(
            201, "Ravi", 25, "Heart Problem"
        );

        Patient p2 = new Patient(
            202, "Kumar", 30, "Skin Allergy"
        );

        Patient p3 = new Patient(
            203, "Suresh", 28, "Chest Pain"
        );

        Hospital hospital = new Hospital();

        hospital.bookAppointment(
            d1, p1, "10-12-2026", "10:00 AM", 800
        );

        hospital.bookAppointment(
            d2, p2, "10-12-2026", "11:00 AM", 500
        );
        hospital.bookAppointment(
            d1, p3, "10-12-2026", "10:00 AM", 800
        );

        hospital.displayAllAppointments();
    }
}

