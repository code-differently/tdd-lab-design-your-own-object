package object.henrriettariverson;

public class Car {

    private String make;
    private String model;
    private int year;
    private double fuelLevel;
    private double fuelCapacity;

    public Car(String make, String model, int year, double fuelLevel, double fuelCapacity) {

        if (make == null || make.isBlank()) {
            throw new IllegalArgumentException("Make cannot be empty");
        }

        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model cannot be empty");
        }

        if (year < 1886) {
            throw new IllegalArgumentException("Invalid car year");
        }

        if (fuelCapacity <= 0) {
            throw new IllegalArgumentException("Fuel capacity must be positive");
        }

        if (fuelLevel < 0 || fuelLevel > fuelCapacity) {
            throw new IllegalArgumentException("Fuel level must be between 0 and capacity");
        }

        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelLevel = fuelLevel;
        this.fuelCapacity = fuelCapacity;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        if (make == null || make.isBlank()) {
            throw new IllegalArgumentException("Make cannot be empty");
        }
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model cannot be empty");
        }
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1886) {
            throw new IllegalArgumentException("Invalid year");
        }
        this.year = year;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel) {
        if (fuelLevel < 0 || fuelLevel > fuelCapacity) {
            throw new IllegalArgumentException("Invalid fuel level");
        }
        this.fuelLevel = fuelLevel;
    }

    public double getFuelCapacity() {
        return fuelCapacity;
    }

    public void setFuelCapacity(double fuelCapacity) {
        if (fuelCapacity <= 0) {
            throw new IllegalArgumentException("Fuel capacity must be positive");
        }
        this.fuelCapacity = fuelCapacity;
    }

    // Custom Method #1
    public void drive(double fuelUsed) {
        if (fuelUsed < 0) {
            throw new IllegalArgumentException("Fuel used cannot be negative");
        }

        if (fuelUsed > fuelLevel) {
            throw new IllegalArgumentException("Not enough fuel");
        }

        fuelLevel -= fuelUsed;
    }

    // Custom Method #2
    public void refuel(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Refuel amount must be positive");
        }

        if (fuelLevel + amount > fuelCapacity) {
            fuelLevel = fuelCapacity;
        } else {
            fuelLevel += amount;
        }
    }
}