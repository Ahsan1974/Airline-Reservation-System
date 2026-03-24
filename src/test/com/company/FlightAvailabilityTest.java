package test.com.company;

import org.junit.Test;
import static org.junit.Assert.*;

public class FlightAvailabilityTest {

    // Mock method for checking seat availability in economy and business class
    public boolean checkSeatAvailability(String flightClass, int availableSeats) {
        return (availableSeats > 0 && (flightClass.equals("economy") || flightClass.equals("business")));
    }

    // Test case for economy class seat availability
    @Test
    public void TestFlightAvailability_WhenSeatsInEconomyAvailable_ReturnTrue() {
        // Arrange
        String flightClass = "economy";
        int availableSeats = 10;  // Mock available seats in economy class

        // Act
        boolean result = checkSeatAvailability(flightClass, availableSeats);

        // Assert
        if (result) {
            System.out.println("✅ Test Passed: Seats are available in economy class.");
        } else {
            System.out.println("❌ Test Failed: Seats should be available in economy class.");
        }
        assertTrue("Seats should be available in economy class", result);
    }

    // Test case for business class seat availability
    @Test
    public void TestFlightAvailability_WhenSeatsInBusinessAvailable_ReturnTrue() {
        // Arrange
        String flightClass = "business";
        int availableSeats = 5;  // Mock available seats in business class

        // Act
        boolean result = checkSeatAvailability(flightClass, availableSeats);

        // Assert
        if (result) {
            System.out.println("✅ Test Passed: Seats are available in business class.");
        } else {
            System.out.println("❌ Test Failed: Seats should be available in business class.");
        }
        assertTrue("Seats should be available in business class", result);
    }

    // Test case for business class seat unavailability
    @Test
    public void TestFlightAvailability_WhenSeatsInBusinessUnavailable_ReturnFalse() {
        // Arrange
        String flightClass = "business";
        int availableSeats = 0;  // Mock no available seats in business class

        // Act
        boolean result = checkSeatAvailability(flightClass, availableSeats);

        // Assert
        if (!result) {
            System.out.println("✅ Test Passed: No seats available in business class as expected.");
        } else {
            System.out.println("❌ Test Failed: Seats should not be available in business class.");
        }
        assertFalse("Seats should not be available in business class", result);
    }
}
