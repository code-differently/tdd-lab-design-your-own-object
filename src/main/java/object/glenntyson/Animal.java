package object.glenntyson;

public class Animal {

    private String name;
    private String species;
    private int age;
    private double weight;
    private boolean isHungry;

    public Animal(String name, String species, int age, double weight, boolean isHungry) {
        setName(name);
        setSpecies(species);
        setAge(age);
        setWeight(weight);
        setHungry(isHungry);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        if (species == null || species.isBlank()) {
            throw new IllegalArgumentException("Species cannot be empty.");
        }
        this.species = species;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        this.age = age;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than 0.");
        }
        this.weight = weight;
    }

    public boolean isHungry() {
        return isHungry;
    }

    public void setHungry(boolean hungry) {
        isHungry = hungry;
    }

    // Custom Method 1
    public void eat(double foodWeight) {
        if (foodWeight <= 0) {
            throw new IllegalArgumentException("Food weight must be greater than 0.");
        }

        weight += foodWeight;
        isHungry = false;
    }

    // Custom Method 2
    public void exercise(double weightLoss) {
        if (weightLoss <= 0) {
            throw new IllegalArgumentException("Weight loss must be greater than 0.");
        }

        weight -= weightLoss;

        if (weight <= 0) {
            throw new IllegalArgumentException("Animal cannot lose that much weight.");
        }

        isHungry = true;
    }

    // Custom Method 3
    public boolean isAdult() {
        return age >= 2;
    }
}