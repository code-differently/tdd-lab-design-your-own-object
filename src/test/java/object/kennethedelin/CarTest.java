package object.kennethedelin;

import object.example.kennethedelin.Car;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CarTest {

    @Test
    void constructorShouldSetAllFieldsCorrectly() {

        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, false);

        // Act / Assert
        assertEquals("Honda", car.getMake());

        assertEquals("Civic", car.getModel());

        assertEquals(2020, car.getYear());

        assertEquals(25000, car.getMileage());

        assertFalse(car.isRunning());
    }

    @Test
    void setMakeShouldUpdateMake() {

        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, false);

        // Act
        car.setMake("Toyota");

        // Assert
        assertEquals("Toyota", car.getMake());
    }

    @Test
    void setModelShouldUpdateModel() {
        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, false);

        // Act
        car.setModel("Corolla");

        // Assert
        assertEquals("Corolla", car.getModel());
    }

    @Test
    void setYearShouldUpdateYear() {
        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, false);

        // Act
        car.setYear(2022);

        // Assert
        assertEquals(2022, car.getYear());
    }

    @Test
    void setMileageShouldUpdateMileage() {
        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, false);

        // Act
        car.setMileage(30000);

        // Assert
        assertEquals(30000, car.getMileage());
    }

    @Test
    void setRunningShouldUpdateRunningStatus() {
        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, false);

        // Act
        car.setRunning(true);

        // Assert
        assertTrue(car.isRunning());
    }

    @Test
    void startCarShouldTurnCarOn() {
        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, false);

        // Act
        car.startCar();

        // Assert
        assertTrue(car.isRunning());
    }

    @Test
    void stopCarShouldTurnCarOff() {
        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, true);

        // Act
        car.stopCar();

        // Assert
        assertFalse(car.isRunning());
    }

    @Test
    void driveShouldIncreaseMileageWhenCarIsRunning() {
        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, true);

        // Act
        car.drive(50);

        // Assert
        assertEquals(25050, car.getMileage());
    }

    @Test
    void constructorShouldThrowWhenMakeIsBlank() {
        // Arrange / Act / Assert
        assertThrows(IllegalArgumentException.class, () -> {

            new Car("", "Civic", 2020, 25000, false);
        });
    }

    @Test
    void setMileageShouldThrowWhenMileageIsNegative() {

        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, false);

        // Act / Assert
        assertThrows(IllegalArgumentException.class, () -> {
            car.setMileage(-1);

        });
    }

    @Test
    void driveShouldThrowWhenCarIsNotRunning() {
        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, false);

        // Act / Assert
        assertThrows(IllegalArgumentException.class, () -> {

            car.drive(10);
        });
    }

    @Test
    void driveShouldThrowWhenMilesAreZeroOrLess() {

        // Arrange
        Car car = new Car("Honda", "Civic", 2020, 25000, true);

        // Act / Assert
        assertThrows(IllegalArgumentException.class, () -> {

            car.drive(0);
        });
    }
}