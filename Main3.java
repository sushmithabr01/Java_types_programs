class Vehicle {
    protected String vehicleNumber;
    protected String brand;
    protected double rentalPricePerDay;
    public Vehicle(String vehicleNumber, String brand, double rentalPricePerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentalPricePerDay = rentalPricePerDay;
    }
    public double calculateRental(int days) {
        return rentalPricePerDay * days;
    }
    public void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rental Price Per Day: Rs." + rentalPricePerDay);
    }
}
class Car extends Vehicle {
    private int numberOfSeats;
    public Car(String vehicleNumber, String brand,
               double rentalPricePerDay, int numberOfSeats) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.numberOfSeats = numberOfSeats;
    }
    @Override
    public double calculateRental(int days) {
        return (rentalPricePerDay + 200) * days;
    }
    @Override
    public void displayDetails() {
        System.out.println("\n--- Car Details ---");
        super.displayDetails();
        System.out.println("Number of Seats: " + numberOfSeats);
    }
}
class Bike extends Vehicle {
    private int engineCC;
    public Bike(String vehicleNumber, String brand,
                double rentalPricePerDay, int engineCC) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.engineCC = engineCC;
    }
    @Override
    public double calculateRental(int days) {
        return (rentalPricePerDay + 50) * days;
    }
    @Override
    public void displayDetails() {
        System.out.println("\n--- Bike Details ---");
        super.displayDetails();
        System.out.println("Engine CC: " + engineCC);
    }
}
class Bus extends Vehicle {
    private int seatingCapacity;
    public Bus(String vehicleNumber, String brand,
               double rentalPricePerDay, int seatingCapacity) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.seatingCapacity = seatingCapacity;
    }
    @Override
    public double calculateRental(int days) {
        return (rentalPricePerDay + 1000) * days;
    }
    @Override
    public void displayDetails() {
        System.out.println("\n--- Bus Details ---");
        super.displayDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }
}
public class Main3 {
    public static void main(String[] args) {
        Car car = new Car("AP01AB1234", "Toyota", 1500, 5);
        Bike bike = new Bike("AP02CD5678", "Honda", 500, 150);
        Bus bus = new Bus("AP03EF9012", "Volvo", 5000, 50);
        int days = 3;
        car.displayDetails();
        System.out.println("Rental for " + days + " days: Rs."
                + car.calculateRental(days));
        bike.displayDetails();
        System.out.println("Rental for " + days + " days: Rs."
                + bike.calculateRental(days));
        bus.displayDetails();
        System.out.println("Rental for " + days + " days: Rs."
                + bus.calculateRental(days));
    }
}
