package object.glenntyson;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AnimalTesT {

    @Test
    void constructorShouldSetFieldsCorrectly() {

        // Arrange
        String name = "Leo";
        String species = "Lion";
        int age = 5;
        double weight = 190.5;
        boolean hungry = true;

        // Act
        Animal animal = new Animal(name, species, age, weight, hungry);

        // Assert
        assertEquals("Leo", animal.getName());
        assertEquals("Lion", animal.getSpecies());
        assertEquals(5, animal.getAge());
        assertEquals(190.5, animal.getWeight());
        assertTrue(animal.isHungry());
    }

    @Test
    void constructorShouldThrowExceptionForBlankName() {

        // Arrange
        String name = "";
        String species = "Tiger";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Animal(name, species, 3, 200, true);
        });
    }

    @Test
    void constructorShouldThrowExceptionForInvalidWeight() {

        // Arrange
        String name = "Max";
        String species = "Dog";
        double weight = 0;

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Animal(name, species, 3, weight, true);
        });
    }

    @Test
    void getAndSetNameShouldWork() {

        // Arrange
        Animal animal = new Animal("Max", "Dog", 3, 25, true);

        // Act
        animal.setName("Buddy");

        // Assert
        assertEquals("Buddy", animal.getName());
    }

    @Test
    void getAndSetSpeciesShouldWork() {

        // Arrange
        Animal animal = new Animal("Max", "Dog", 3, 25, true);

        // Act
        animal.setSpecies("Wolf");

        // Assert
        assertEquals("Wolf", animal.getSpecies());
    }

    @Test
    void getAndSetAgeShouldWork() {

        // Arrange
        Animal animal = new Animal("Max", "Dog", 3, 25, true);

        // Act
        animal.setAge(4);

        // Assert
        assertEquals(4, animal.getAge());
    }

    @Test
    void setAgeShouldThrowExceptionForNegativeValue() {

        // Arrange
        Animal animal = new Animal("Max", "Dog", 3, 25, true);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            animal.setAge(-1);
        });
    }

    @Test
    void getAndSetWeightShouldWork() {

        // Arrange
        Animal animal = new Animal("Max", "Dog", 3, 25, true);

        // Act
        animal.setWeight(30);

        // Assert
        assertEquals(30, animal.getWeight());
    }

    @Test
    void setWeightShouldThrowExceptionForZeroWeight() {

        // Arrange
        Animal animal = new Animal("Max", "Dog", 3, 25, true);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            animal.setWeight(0);
        });
    }

    @Test
    void getAndSetHungryShouldWork() {

        // Arrange
        Animal animal = new Animal("Max", "Dog", 3, 25, true);

        // Act
        animal.setHungry(false);

        // Assert
        assertFalse(animal.isHungry());
    }

    @Test
    void eatShouldIncreaseWeightAndRemoveHunger() {

        // Arrange
        Animal animal = new Animal("Bella", "Cat", 2, 10, true);

        // Act
        animal.eat(2);

        // Assert
        assertEquals(12, animal.getWeight());
        assertFalse(animal.isHungry());
    }

    @Test
    void eatShouldThrowExceptionForInvalidFoodWeight() {

        // Arrange
        Animal animal = new Animal("Bella", "Cat", 2, 10, true);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            animal.eat(0);
        });
    }

    @Test
    void exerciseShouldDecreaseWeightAndMakeAnimalHungry() {

        // Arrange
        Animal animal = new Animal("Rocky", "Dog", 4, 40, false);

        // Act
        animal.exercise(5);

        // Assert
        assertEquals(35, animal.getWeight());
        assertTrue(animal.isHungry());
    }

    @Test
    void exerciseShouldThrowExceptionIfWeightLossTooHigh() {

        // Arrange
        Animal animal = new Animal("Rocky", "Dog", 4, 10, false);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            animal.exercise(20);
        });
    }

    @Test
    void isAdultShouldReturnTrueForAgeTwoOrMore() {

        // Arrange
        Animal animal = new Animal("Simba", "Lion", 3, 150, true);

        // Act
        boolean result = animal.isAdult();

        // Assert
        assertTrue(result);
    }

    @Test
    void isAdultShouldReturnFalseForYoungAnimals() {

        // Arrange
        Animal animal = new Animal("Kit", "Fox", 1, 8, true);

        // Act
        boolean result = animal.isAdult();

        // Assert
        assertFalse(result);
    }
}