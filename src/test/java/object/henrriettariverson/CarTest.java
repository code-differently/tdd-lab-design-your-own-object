package object.henrriettariverson;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CarTest {

    @Test
    void constructorHappyPath() {

        // Arrange
        String make = "Toyota";
        String model = "Camry";

        // Act
        Car car = new Car(make, model, 2020, 10, 50);

        // Assert
        assertEquals("Toyota", car.getMake());
        assertEquals("Camry", car.getModel());
        assertEquals(2020, car.getYear());
        assertEquals(10, car.getFuelLevel());
        assertEquals(50, car.getFuelCapacity());
    }

    @Test
    void constructorInvalidYearThrowsException() {

        // Arrange / Act / Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Car("Toyota", "Camry", 1700, 10, 50);
        });
    }

    @Test
    void testGettersAndSetters() {

        // Arrange
        Car car = new Car("Honda", "Civic", 2019, 5, 40);

        // Act
        car.setMake("Ford");
        car.setModel("Focus");
        car.setYear(2021);
        car.setFuelLevel(8);
        car.setFuelCapacity(45);

        // Assert
        assertEquals("Ford", car.getMake());
        assertEquals("Focus", car.getModel());
        assertEquals(2021, car.getYear());
        assertEquals(8, car.getFuelLevel());
        assertEquals(45, car.getFuelCapacity());
    }

    @Test
    void driveReducesFuel() {

        // Arrange
        Car car = new Car("Tesla", "Model S", 2022, 20, 100);

        // Act
        car.drive(5);

        // Assert
        assertEquals(15, car.getFuelLevel());
    }

    @Test
    void driveTooMuchFuelThrowsException() {

        // Arrange
        Car car = new Car("Tesla", "Model S", 2022, 5, 100);

        // Act / Assert
        assertThrows(IllegalArgumentException.class, () -> {
            car.drive(10);
        });
    }

    @Test
    void refuelAddsFuel() {

        // Arrange
        Car car = new Car("Ford", "Mustang", 2020, 10, 50);

        // Act
        car.refuel(10);

        // Assert
        assertEquals(20, car.getFuelLevel());
    }

    @Test
    void refuelCapsAtFuelCapacity() {

        // Arrange
        Car car = new Car("Ford", "Mustang", 2020, 45, 50);

        // Act
        car.refuel(10);

        // Assert
        assertEquals(50, car.getFuelLevel());
    }

    @Test
    void refuelNegativeAmountThrowsException() {

        // Arrange
        Car car = new Car("Ford", "Mustang", 2020, 20, 50);

        // Act / Assert
        assertThrows(IllegalArgumentException.class, () -> {
            car.refuel(-5);
        });
    }

    @Test
    void setMakeWithEmptyStringThrowsException() {

        // Arrange
        Car car = new Car("Toyota", "Corolla", 2021, 10, 50);

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
            car.setMake("");
        });
    }

    @Test
    void setFuelLevelGreaterThanCapacityThrowsException() {

        // Arrange
        Car car = new Car("Honda", "Accord", 2020, 10, 50);

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
            car.setFuelLevel(100);
        });
    }

    @Test
    void constructorInvalidMakeThrowsException() {

        // Arrange + Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Car("", "Civic", 2020, 10, 50);
        });
    }

    @Test
    void constructorInvalidFuelCapacityThrowsException() {

        // Arrange + Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Car("Honda", "Civic", 2020, 10, 0);
        });
    }

    @Test
    void constructorFuelLevelGreaterThanCapacityThrowsException() {

        // Arrange + Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Car("Honda", "Civic", 2020, 60, 50);
        });
    }

    @Test
    void setYearInvalidThrowsException() {

        // Arrange
        Car car = new Car("Toyota", "Camry", 2020, 10, 50);

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
            car.setYear(1700);
        });
    }

    @Test
    void driveNegativeFuelThrowsException() {

        // Arrange
        Car car = new Car("Tesla", "Model 3", 2023, 20, 60);

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
            car.drive(-1);
        });
    }

    @Test
    void refuelExactlyToCapacity() {

        // Arrange
        Car car = new Car("Ford", "Fusion", 2020, 40, 50);

        // Act
        car.refuel(10);

        // Assert
        assertEquals(50, car.getFuelLevel());
    }

}
