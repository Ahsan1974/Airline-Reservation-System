package test.com.company;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FlightArrivalTest {

    // Mock method to simulate flight arrival status
    private boolean checkFlightArrival(String flightNumber, String scheduledArrivalTime, String actualArrivalTime) {
        // Logic to compare scheduled and actual arrival times
        // If actual time is equal to or earlier than scheduled time, return true (on time or early)
        return actualArrivalTime.compareTo(scheduledArrivalTime) <= 0;
    }

    // Test case: When the flight arrives on time
    @Test
    public void TestFlightArrival_WhenFlightArrivesOnTime_ReturnTrue() {
        // Test input: flight is on time
        String flightNumber = "AA123";
        String scheduledArrivalTime = "10:00 AM";
        String actualArrivalTime = "09:50 AM"; // Arrived 10 minutes early

        // Call the method and assert the result
        boolean result = checkFlightArrival(flightNumber, scheduledArrivalTime, actualArrivalTime);
        assertTrue(result, "Flight should arrive on time or earlier");

        System.out.println("✅ Test Passed: Flight " + flightNumber + " arrived on time or early as expected.");
    }

    // Test case: When the flight is delayed
    @Test
    public void TestFlightArrival_WhenFlightIsDelayed_ReturnFalse() {
        // Test input: flight is delayed
        String flightNumber = "BB456";
        String scheduledArrivalTime = "02:00 PM";
        String actualArrivalTime = "02:30 PM"; // 30 minutes delayed

        // Call the method and assert the result
        boolean result = checkFlightArrival(flightNumber, scheduledArrivalTime, actualArrivalTime);
        assertFalse(result, "Flight should not arrive on time (delayed)");

        System.out.println("✅ Test Passed: Flight " + flightNumber + " was delayed as expected.");
    }
}
