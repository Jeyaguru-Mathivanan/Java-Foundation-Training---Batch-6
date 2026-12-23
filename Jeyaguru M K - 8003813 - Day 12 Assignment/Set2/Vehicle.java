enum VehicleType {
    BIKE(500.0),
    CAR(1500.0),
    VAN(2500.0);

    private final double dailyRate;

    VehicleType(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public double getDailyRate() {
        return dailyRate;
    }
}

interface Insurable {
    double calculateInsurance();
    String getCoverageDetails();
}

public abstract class Vehicle {
    private String registrationNumber;
    private String model;
    private VehicleType type;

    public Vehicle(String registrationNumber, String model, VehicleType type) {
        setRegistrationNumber(registrationNumber);
        this.model = model;
        this.type = type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        if (registrationNumber == null || !registrationNumber.matches("[A-Z]{2}-\\d{2}-[A-Z]{1,2}-\\d{4}")) {
            throw new IllegalArgumentException("Invalid Registration Number! Expected format: 'TN-01-AB-1234'.");
        }
        this.registrationNumber = registrationNumber;
    }

    public String getModel() {
        return model;
    }

    public VehicleType getType() {
        return type;
    }

    public abstract double lateFee(int lateDays);
}

class Car extends Vehicle implements Insurable {
    private boolean isLuxury;

    public Car(String registrationNumber, String model, boolean isLuxury) {
        super(registrationNumber, model, VehicleType.CAR);
        this.isLuxury = isLuxury;
    }

    public boolean isLuxury() {
        return isLuxury;
    }

    @Override
    public double lateFee(int lateDays) {
        if (lateDays <= 0) return 0;
        return lateDays * (isLuxury ? 800.0 : 500.0);
    }

    @Override
    public double calculateInsurance() {
        return isLuxury ? 400.0 : 200.0;
    }

    @Override
    public String getCoverageDetails() {
        return isLuxury ? "Comprehensive Luxury Cover" : "Standard Third-Party + Collision";
    }
}

class Bike extends Vehicle {
    private int engineCC;

    public Bike(String registrationNumber, String model, int engineCC) {
        super(registrationNumber, model, VehicleType.BIKE);
        this.engineCC = engineCC;
    }

    public int getEngineCC() {
        return engineCC;
    }

    @Override
    public double lateFee(int lateDays) {
        if (lateDays <= 0) return 0;
        return lateDays * 150.0; // Flat ₹150/day late fee
    }
}

class Van extends Vehicle implements Insurable {
    private double cargoCapacityKg;

    public Van(String registrationNumber, String model, double cargoCapacityKg) {
        super(registrationNumber, model, VehicleType.VAN);
        this.cargoCapacityKg = cargoCapacityKg;
    }

    public double getCargoCapacityKg() {
        return cargoCapacityKg;
    }

    @Override
    public double lateFee(int lateDays) {
        if (lateDays <= 0) return 0;
        return lateDays * (cargoCapacityKg > 1000 ? 1000.0 : 700.0);
    }

    @Override
    public double calculateInsurance() {
        return 350.0;
    }

    @Override
    public String getCoverageDetails() {
        return "Commercial Transit & Cargo Insurance";
    }
}
