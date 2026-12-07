interface VehicleControl {

    void start();

    void stop();

    void accelerate();
}

class Car implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Car started using the ignition key.");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped using the brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Car accelerates by pressing the accelerator pedal.");
    }
}

class Bike implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Bike started using the self-start button.");
    }

    @Override
    public void stop() {
        System.out.println("Bike stopped using the hand and foot brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Bike accelerates by twisting the throttle.");
    }
}

class ElectricScooter implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Electric scooter started using the power button.");
    }

    @Override
    public void stop() {
        System.out.println("Electric scooter stopped using the electric brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Electric scooter accelerates using the throttle.");
    }
}

public class Main24 {

    public static void main(String[] args) {

        VehicleControl car = new Car();
        VehicleControl bike = new Bike();
        VehicleControl scooter = new ElectricScooter();

        System.out.println("--- Car Operations ---");
        car.start();
        car.accelerate();
        car.stop();

        System.out.println("\n--- Bike Operations ---");
        bike.start();
        bike.accelerate();
        bike.stop();

        System.out.println("\n--- Electric Scooter Operations ---");
        scooter.start();
        scooter.accelerate();
        scooter.stop();
    }
}

