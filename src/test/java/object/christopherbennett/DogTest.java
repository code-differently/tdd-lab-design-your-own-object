package object.christopherbennett;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DogTest {

    @Test
    public void testNewDogsCanBeMade() {

        Dog michaelDog = new Dog("Lola", "Pincher", "small", 14, 100);

        Assertions.assertEquals("Lola", michaelDog.getName());
        Assertions.assertEquals("Pincher", michaelDog.getBreed());
        Assertions.assertEquals("small", michaelDog.getSize());
        Assertions.assertEquals(14, michaelDog.getAge());
        Assertions.assertEquals(100, michaelDog.getHappinessLevel());
    }

    @Test public void testDogSetters() {
        Dog newDog = new Dog("NewDog", "NewBreed", "medium", 10, 60);

        newDog.setBreed("beagle");
        newDog.setAge(11);
        newDog.setName("Barks");
        newDog.setHappinessLevel(80);

        Assertions.assertEquals("beagle", newDog.getBreed());
        Assertions.assertEquals(11, newDog.getAge());
        Assertions.assertEquals("Barks", newDog.name);
        Assertions.assertEquals(80, newDog.getHappinessLevel());
    }


    @Test
    public void testIfDogTooBigToBite() {

        Dog bobbyDog = new Dog("Zeus", "pitbull", "large", 3, 100);
        Assertions.assertEquals(false, bobbyDog.bite());
    }

    @Test
    public void testIfDogCantBarkIfOld() {
        Dog jordanDog = new Dog("LilBitey", "pug", "medium", 15, 100);
        Assertions.assertEquals(false, jordanDog.bite());
    }

    @Test
    public void testIfDogBreedCantBark() {
        Dog corgiDog = new Dog("Corgs", "corgi", "medium", 8, 87);
        Assertions.assertEquals(false, corgiDog.bark());
    }

    @Test
    public void testIfDogNamedPrincessCanBite() {
        Dog princessDog = new Dog("Princess", "pitbull", "large", 11, 75);
        Assertions.assertEquals(true, princessDog.bite());
    }

    @Test
    public void testIfhappyDogsCantBark() {
        Dog happyDog = new Dog("Happy", "labrador", "large", 7, 99);
        Assertions.assertEquals(false, happyDog.bark());
    }

    @Test
    public void testIfSadDogsCantBark() {
        Dog sadDog = new Dog("Droppy", "bloodhound", "large", 9, 29);
        Assertions.assertEquals(false, sadDog.bark());
    }

    @Test
    public void testDogCorrectSize() {

        Dog dog2 = new Dog("bigBeag", "beagle", "kinda big", 10, 49);
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            dog2.setSize("Random Size");
        });
    }

    @Test
    public void testDogSetHappiness() {
        Dog dog3 = new Dog("Dogman", "puggle", "medium", 10, 50);
        Dog dog4 = new Dog("Big Dog", "great dane", "large", 10, 5);

        dog3.setHappinessLevel(1001);
        dog4.setHappinessLevel(-5);

        Assertions.assertEquals(100, dog3.getHappinessLevel());
        Assertions.assertEquals(1, dog4.getHappinessLevel());
    }

}
