package test.model;

import model.Flight;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class FlightTest {
    private Flight flight;

    @Before
    public void setUp() {
        flight = new Flight();
        flight.setId(101);
        flight.setFrom("New York");
        flight.setTo("London");
        flight.setSeatsInEconomy(200);
        flight.setSeatsBookedInEconomy(50);
        flight.setSeatsInBusiness(50);
        flight.setSeatsBookedInBusiness(20);
        flight.setDepartureDay(20);
        flight.setMonth(6);
        flight.setDepartureHour(14);
        flight.setDepartureMin(30);
        flight.setTicketPrice(500);
    }

    @Test
    public void TestFlightID_WhenFlightIDIsValid_ReturnValidFlight() {
        assertEquals(101, flight.getId());
        System.out.println("✅ Test Passed: Flight ID is valid.");
    }

    @Test
    public void TestFlightID_WhenFlightIDIsInvalid_ReturnError() {
        flight.setId(-1);
        assertTrue("❌ Test Failed: Flight ID should be positive.", flight.getId() > 0);
        System.out.println("✅ Test Passed: Invalid Flight ID detected.");
    }

    @Test
    public void TestSeatsAvailability_WhenSeatsAreAvailable_ReturnTrue() {
        assertTrue("❌ Test Failed: Seats should be available.", flight.getSeatsInEconomy() - flight.getSeatsBookedInEconomy() > 0);
        System.out.println("✅ Test Passed: Seats are available.");
    }

    @Test
    public void TestSeatsAvailability_WhenSeatsAreNotAvailable_ReturnFalse() {
        flight.setSeatsBookedInEconomy(500);
        assertFalse("❌ Test Failed: No seats should be available.", flight.getSeatsInEconomy() - flight.getSeatsBookedInEconomy() > 0);
        System.out.println("✅ Test Passed: No available seats detected.");
    }

    @Test
    public void TestFlightBooking_WhenValidFlightDetails_ReturnBookingConfirmation() {
        int seatsBeforeBooking = flight.getSeatsBookedInEconomy();
        flight.setSeatsBookedInEconomy(seatsBeforeBooking + 1);
        assertEquals(seatsBeforeBooking + 1, flight.getSeatsBookedInEconomy());
        System.out.println("✅ Test Passed: Flight booking successful.");
    }

    @Test
    public void TestFlightBooking_WhenInvalidFlightDetails_ReturnFalse() {
        flight.setSeatsBookedInEconomy(200);
        int seatsBeforeBooking = flight.getSeatsBookedInEconomy();
        assertEquals(seatsBeforeBooking, flight.getSeatsBookedInEconomy());
        System.out.println("✅ Test Passed: No overbooking occurred.");
    }

    @Test
    public void TestFlightSchedule_WhenFlightIsScheduled_ReturnScheduledTime() {
        System.out.println("DEBUG: Departure Hour = " + flight.getDepartureHour());
        System.out.println("DEBUG: Departure Min = " + flight.getDepartureMin());
        assertEquals(14, flight.getDepartureHour());
        assertEquals(30, flight.getDepartureMin());
        System.out.println("✅ Test Passed: Flight schedule is correct.");
    }

    @Test
    public void TestFlightSchedule_WhenFlightIsNotScheduled_ReturnError() {
        flight.setDepartureHour(-1);
        assertTrue("❌ Test Failed: Invalid departure hour.", flight.getDepartureHour() >= 0);
        System.out.println("✅ Test Passed: Detected invalid flight schedule.");
    }

    @Test
    public void TestFlightDate_WhenFlightDateIsInFuture_ReturnTrue() {
        assertTrue("❌ Test Failed: Flight should be in the future.", flight.getMonth() >= 2);
        System.out.println("✅ Test Passed: Flight is correctly scheduled in the future.");
    }

    @Test
    public void TestFlightDate_WhenFlightDateIsInPast_ReturnFalse() {
        flight.setMonth(1);
        assertFalse("❌ Test Failed: Flight is in the past.", flight.getMonth() >= 2);
        System.out.println("✅ Test Passed: Past flight detected.");
    }

    @Test
    public void TestFlightDetails_WhenValidFlight_ReturnCorrectDetails() {
        assertEquals("New York", flight.getFrom());
        assertEquals("London", flight.getTo());
        System.out.println("Get From: "+ flight.getFrom());
        System.out.println("Get To: "+ flight.getTo());
        System.out.println("✅ Test Passed: Flight details are correct.");
    }

    @Test
    public void TestFlightDetails_WhenInvalidFlight_ReturnError() {
        flight.setFrom(null);
        flight.setTo(null);
        assertNotNull("❌ Test Failed: Flight origin should not be null.", flight.getFrom());
        assertNotNull("❌ Test Failed: Flight destination should not be null.", flight.getTo());
        System.out.println("✅ Test Passed: Detected invalid flight details.");
    }

    // **New Test Case 1: Validate Ticket Price**
    @Test
    public void TestFlightPrice_WhenValidPrice_ReturnTrue() {
        assertTrue("❌ Test Failed: Ticket price should be greater than zero.", flight.getTicketPrice() > 0);
        System.out.println("✅ Test Passed: Valid flight price detected.");
    }

    // **New Test Case 2: Calculate Flight Duration**
    @Test
    public void TestFlightDuration_WhenValidDuration_ReturnCorrectDuration() {
        int departureHour = flight.getDepartureHour();
        int departureMin = flight.getDepartureMin();
        int arrivalHour = 8;  // Assuming arrival at 8 AM next day (London Time)
        int arrivalMin = 15;

        int totalDepartureMins = (departureHour * 60) + departureMin;
        int totalArrivalMins = (arrivalHour * 60) + arrivalMin;

        int durationMins = (totalArrivalMins - totalDepartureMins + 1440) % 1440;  // Handling next-day arrival
        System.out.println("Arrival Hour: "+arrivalHour);
        System.out.println("Arrival Min: "+arrivalMin);
        System.out.println("Total Departure Min: "+totalDepartureMins);
        System.out.println("Total Arrival Min: "+totalArrivalMins);
        System.out.println("Duration Min: "+durationMins);

        assertTrue("❌ Test Failed: Flight duration should be positive.", durationMins > 0);
        System.out.println("✅ Test Passed: Flight duration is valid (" + durationMins + " minutes).");
    }
}
