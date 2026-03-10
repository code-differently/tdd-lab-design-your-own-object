package amanidrummond;

public class CarRental {

    private String customerName;
    private String carModel;
    private int rentalDays;
    private double dailyRate;
    private boolean luxury;

    public CarRental(String customerName, String carModel, int rentalDays, double dailyRate, boolean luxury) {
        if (rentalDays <= 0) {
            throw new IllegalArgumentException("Rental days must be greater than 0");
        }
        if (dailyRate <= 0) {
            throw new IllegalArgumentException("Daily rate must be greater than 0");
        }

        this.customerName = customerName;
        this.carModel = carModel;
        this.rentalDays = rentalDays;
        this.dailyRate = dailyRate;
        this.luxury = luxury;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCarModel() {
        return carModel;
    }

    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        if (rentalDays <= 0) {
            throw new IllegalArgumentException("Rental days must be greater than 0");
        }
        this.rentalDays = rentalDays;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        if (dailyRate <= 0) {
            throw new IllegalArgumentException("Daily rate must be greater than 0");
        }
        this.dailyRate = dailyRate;
    }

    public boolean isLuxury() {
        return luxury;
    }

    public void setLuxury(boolean luxury) {
        this.luxury = luxury;
    }

    public double calculateTotalCost() {
        double total = rentalDays * dailyRate;
        if (luxury) {
            total += 100;
        }
        return total;
    }

    public boolean qualifiesForDiscount() {
        return rentalDays >= 7;
    }
}
