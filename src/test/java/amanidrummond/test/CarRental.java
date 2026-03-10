package amanidrummond.test;

import amanidrummond.CarRental;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarRentalTest {

    @Test
    void constructorHappyPath() {
        // Arrange
        CarRental rental = new CarRental("Alex", "Toyota Camry", 5, 40.0, false);

        // Act / Assert
        assertEquals("Alex", rental.getCustomerName());
        assertEquals("Toyota Camry", rental.getCarModel());
        assertEquals(5, rental.getRentalDays());
        assertEquals(40.0, rental.getDailyRate());
        assertFalse(rental.isLuxury());
    }

    @Test
    void constructorThrowsWhenRentalDaysIsZero() {
        // Arrange / Act / Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new CarRental("Alex", "Toyota Camry", 0, 40.0, false);
        });
    }

    @Test
    void constructorThrowsWhenDailyRateIsZero() {
        // Arrange / Act / Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new CarRental("Alex", "Toyota Camry", 5, 0, false);
        });
    }

    @Test
    void settersAndGettersWork() {
        // Arrange
        CarRental rental = new CarRental("Alex", "Toyota Camry", 5, 40.0, false);

        // Act
        rental.setCustomerName("Jordan");
        rental.setCarModel("Honda Civic");
        rental.setRentalDays(10);
        rental.setDailyRate(55.0);
        rental.setLuxury(true);

        // Assert
        assertEquals("Jordan", rental.getCustomerName());
        assertEquals("Honda Civic", rental.getCarModel());
        assertEquals(10, rental.getRentalDays());
        assertEquals(55.0, rental.getDailyRate());
        assertTrue(rental.isLuxury());
    }

    @Test
    void setRentalDaysThrowsForNegativeValue() {
        // Arrange
        CarRental rental = new CarRental("Alex", "Toyota Camry", 5, 40.0, false);

        // Act / Assert
        assertThrows(IllegalArgumentException.class, () -> {
            rental.setRentalDays(-2);
        });
    }

    @Test
    void setDailyRateThrowsForNegativeValue() {
        // Arrange
        CarRental rental = new CarRental("Alex", "Toyota Camry", 5, 40.0, false);

        // Act / Assert
        assertThrows(IllegalArgumentException.class, () -> {
            rental.setDailyRate(-10.0);
        });
    }

    @Test
    void calculateTotalCostWithoutLuxuryFee() {
        // Arrange
        CarRental rental = new CarRental("Alex", "Toyota Camry", 5, 40.0, false);

        // Act
        double total = rental.calculateTotalCost();

        // Assert
        assertEquals(200.0, total);
    }

    @Test
    void calculateTotalCostWithLuxuryFee() {
        // Arrange
        CarRental rental = new CarRental("Alex", "BMW 7 Series", 3, 100.0, true);

        // Act
        double total = rental.calculateTotalCost();

        // Assert
        assertEquals(400.0, total);
    }

    @Test
    void qualifiesForDiscountReturnsTrueWhenRentalDaysIsSevenOrMore() {
        // Arrange
        CarRental rental = new CarRental("Alex", "Toyota Camry", 7, 40.0, false);

        // Act
        boolean result = rental.qualifiesForDiscount();

        // Assert
        assertTrue(result);
    }

    @Test
    void qualifiesForDiscountReturnsFalseWhenRentalDaysIsLessThanSeven() {
        // Arrange
        CarRental rental = new CarRental("Alex", "Toyota Camry", 3, 40.0, false);

        // Act
        boolean result = rental.qualifiesForDiscount();

        // Assert
        assertFalse(result);
    }
}
