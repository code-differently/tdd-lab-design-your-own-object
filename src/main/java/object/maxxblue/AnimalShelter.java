package object.maxxblue;



public class AnimalShelter {
    private String shelterName;
    private String location;
    private String phoneNumber;
    private int capacity;
    private int currentAnimals;

    public AnimalShelter(String shelterName, String location, String phoneNumber, int capacity, int currentAnimals) {
        if (capacity > 10) {
            throw new IllegalArgumentException("We are at CAPACITY!!");
        }

        if (currentAnimals > capacity) {
            throw new IllegalArgumentException("Current animals cannot be more than capacity.");
        }

        this.shelterName = shelterName;
        this.location = location;
        this.phoneNumber = phoneNumber;
        this.capacity = capacity;
        this.currentAnimals = currentAnimals;
    }

    public String getShelterName() {
        return shelterName;
    }

    public void setShelterName(String shelterName) {
        this.shelterName = shelterName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity > 10) {
            throw new IllegalArgumentException("We are at CAPACITY!!");
        }
        if (currentAnimals > capacity) {
            throw new IllegalArgumentException("Capacity cannot be less than current animals.");
        }
        this.capacity = capacity;
    }

    public int getCurrentAnimals() {
        return currentAnimals;
    }

    public void setCurrentAnimals(int currentAnimals) {
        if (currentAnimals > capacity) {
            throw new IllegalArgumentException("Current animals cannot be more than capacity.");
        }
        this.currentAnimals = currentAnimals;
    }

    public String getAddress() {
        return location;
    }

    public boolean isAtCapacity() {
        return currentAnimals >= capacity;
    }
}