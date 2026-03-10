package object.example.kennethedelin;

public class Car {

    private String make;

    private String model;

    private int year;

    private int mileage;

    private boolean isRunning;

    public Car(String make, String model, int year, int mileage, boolean isRunning) {

        setMake(make);

        setModel(model);

        setYear(year);

        setMileage(mileage);

        this.isRunning = isRunning;
    }

    public String getMake() {

        return make;
    }

    public void setMake(String make) {

        if (make == null || make.isBlank()) {

            throw new IllegalArgumentException("Make cannot be blank");
        }
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.isBlank()) {

            throw new IllegalArgumentException("Model cannot be blank");

        }
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1886 || year > 2035) {

            throw new IllegalArgumentException("Year must be between 1886 and 2035");

        }
        this.year = year;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        if (mileage < 0) {

            throw new IllegalArgumentException("Mileage cannot be negative");
        }
        this.mileage = mileage;
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void setRunning(boolean running) {
        isRunning = running;
    }

    public void startCar() {
        isRunning = true;
    }

    public void stopCar() {
        isRunning = false;
    }

    public void drive(int miles) {
        if (!isRunning) {

            throw new IllegalArgumentException("Car must be running to drive");
        }
        if (miles <= 0) {

            throw new IllegalArgumentException("Miles must be greater than zero");
        }
        mileage += miles;
    }
}