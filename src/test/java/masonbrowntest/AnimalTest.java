package masonbrowntest;

import masonbrown.Animal;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnimalTest {

    @Test
    public void constructorShouldCreateAnimalWithValidData() {

        // Arrange
        Animal animal = new Animal("Meow", 3, "Marco", 15.5, "Coal");

        // Act + Assert
        assertEquals("Meow", animal.getSound());
        assertEquals(3, animal.getAge());
        assertEquals("Marco", animal.getName());
        assertEquals(15.5, animal.getMaxSpeed());
        assertEquals("Coal", animal.getColor());
    }

    @Test
    public void constructorWithNegativeAgeShouldThrowException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Animal("Meow", -1, "Marco", 15.5, "Coal")
        );
    }

    @Test
    public void setSoundShouldUpdateSound() {

        // Arrange
        Animal animal = new Animal("Meow", 3, "Marco", 15.5, "Coal");

        // Act
        animal.setSound("Roar");

        // Assert
        assertEquals("Roar", animal.getSound());
    }

    @Test
    public void setAgeShouldUpdateAge() {

        // Arrange
        Animal animal = new Animal("Meow", 3, "Marco", 15.5, "Coal");

        // Act
        animal.setAge(5);

        // Assert
        assertEquals(5, animal.getAge());
    }

    @Test
    public void setAgeWithNegativeValueShouldThrowException() {

        // Arrange
        Animal animal = new Animal("Meow", 3, "Marco", 15.5, "Coal");

        // Act + Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> animal.setAge(-1)
        );
    }

    @Test
    public void setColorShouldUpdateColor() {

        // Arrange
        Animal animal = new Animal("Meow", 3, "Marco", 15.5, "Coal");

        // Act
        animal.setColor("Brown");

        // Assert
        assertEquals("Brown", animal.getColor());
    }

    @Test
    public void makeSoundShouldReturnSound() {

        // Arrange
        Animal animal = new Animal("Meow", 3, "Marco", 15.5, "Coal");

        // Act
        String result = animal.makeSound();

        // Assert
        assertEquals("Meow", result);
    }

    @Test
    public void isFastShouldReturnTrueWhenSpeedGreaterThan10() {

        // Arrange
        Animal animal = new Animal("Meow", 3, "Marco", 15.5, "Coal");

        // Act
        boolean result = animal.isFast();

        // Assert
        assertTrue(result);
    }

    @Test
    public void isFastShouldReturnFalseWhenSpeedLessThanOrEqualTo10() {

        // Arrange
        Animal animal = new Animal("Meow", 3, "Marco", 5, "Coal");

        // Act
        boolean result = animal.isFast();

        // Assert
        assertFalse(result);
    }
}
