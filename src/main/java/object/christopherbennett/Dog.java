package object.christopherbennett;

public class Dog {
    public String name;
    public String breed;
    public String size;
    public int age;
    public int happinessLevel;


    public Dog(String name, String breed, String size, int age, int happinessLevel) {
        this.name = name;
        this.breed = breed;
        this.size = size;
        this.age = age;
        this.happinessLevel = happinessLevel;
    }

    public String getName() {
        return name;
    }

    public String getBreed() {
        return breed;
    }

    public String getSize() {
        return size;
    }

    public int getAge() {
        return age;
    }

    public int getHappinessLevel() {
        return happinessLevel;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public void setSize(String size) {
        if(!size.equals("small") && !size.equals("medium") && !size.equals("large")) {
            throw new IllegalArgumentException("Invalid size: " + size + ". t has to be Small, Medium or Large!");
        }
        this.size = size;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setHappinessLevel(int happinessLevel) {
        if(happinessLevel > 100) {
            System.out.println("Happiness Overload!");
            System.out.println("Resetting to 100.");
            happinessLevel = 100;
        }

        if(happinessLevel < 0) {
            System.out.println("Happiness underload!");
            System.out.println("Resetting to 1.");
            happinessLevel = 1;
        }

        this.happinessLevel = happinessLevel;
    }

    public boolean bark() {

        if(breed.toLowerCase().equals("corgi")) {
            System.out.println("Corgis cannot bark!");
            return false;
        }

        if(happinessLevel <= 30) {
            System.out.println("This dog is too sad to Bark!");
            return false;
        }

        if(happinessLevel >= 90) {
            System.out.println("This dog is too happy to Bark!");
            return false;
        }

        System.out.println("Bark! Bark!");
        return true;
    }

    public boolean bite() {

        if(name.toLowerCase().equals("princess") || name.toLowerCase().equals("cupcake")) {
            System.out.println("All dogs named Princess or Cupcake will bite anyone!");
            System.out.println("Bite Bite Chomp!");
            return true;
        }

        if(age >= 11) {
            System.out.println("This dog is too old to bite!");
            return false;
        }

        if(size.equals("small")) {
            System.out.println("Bite Bite Chomp!");
            return true;
        }
        else {
            System.out.println("Nope, all dogs know this important fact:");
            System.out.println("Only Small Dogs are allowed to bite people!");
        }
        return false;
    }
}
