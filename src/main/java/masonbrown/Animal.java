package masonbrown;

public class Animal {

    private String sound;
    private int age;
    private String name;
    private double maxSpeed;
    private String color;

    // Constructor
    public Animal(String sound, int age, String name, double maxSpeed, String color) {

        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }

        this.sound = sound;
        this.age = age;
        this.name = name;
        this.maxSpeed = maxSpeed;
        this.color = color;
    }

    // Getters
    public String getSound() {
        return sound;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public String getColor() {
        return color;
    }

    // Setters
    public void setSound(String sound) {
        this.sound = sound;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMaxSpeed(double maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // Custom Method 1
    public String makeSound() {
        return sound;
    }

    // Custom Method 2
    public boolean isFast() {
        return maxSpeed > 10;
    }

    @Override
    public String toString() {
        return name + " is a " + color + " animal that makes the sound " + sound;
    }
}

