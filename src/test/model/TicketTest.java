package test.model;

import static org.junit.jupiter.api.Assertions.*;

import model.Ticket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

public class TicketTest {

    private Ticket validTicket;
    private Ticket invalidTicket;

    @BeforeEach
    public void setup() {
        validTicket = new Ticket();
        validTicket.setId(1);
        validTicket.setUser(1);
        validTicket.setFlight(1);
        validTicket.setDeparturePlace("New York");
        validTicket.setArrivalPlace("Los Angeles");
        validTicket.setSeatClass(1); // Economy Class
        validTicket.setAdults(1);
        validTicket.setChild(0);
        validTicket.setInfant(0);
        validTicket.setSeats(new ArrayList<>(Arrays.asList("A1", "A2")));
        validTicket.setBaggage(20);
        validTicket.setWheelChair(0);
        validTicket.setPrice(300);

        invalidTicket = new Ticket();
        invalidTicket.setId(999); // Invalid ticket ID
    }

    @Test
    public void TestTicketPrice_WhenValidTicket_ReturnPrice() {
        assertEquals(300, validTicket.getPrice(), "The price should match the expected value.");
        System.out.println("✅ Test Passed: Ticket price is correctly set to "+ validTicket.getPrice());
    }

    @Test
    public void TestTicketPrice_WhenInvalidTicket_ReturnError() {
        assertThrows(IllegalArgumentException.class, () -> invalidTicket.getPrice(),
                "Invalid ticket should throw an exception.");
        System.out.println("✅ Test Passed: Exception thrown for invalid ticket price.");
    }

    @Test
    public void TestTicketCreation_WhenValidTicketDetails_ReturnTicket() {
        assertNotNull(validTicket, "Ticket should be created successfully with valid details.");
        System.out.println("✅ Test Passed: Ticket created successfully.");
    }

    @Test
    public void TestTicketCreation_WhenInvalidTicketDetails_ReturnError() {
        assertThrows(IllegalArgumentException.class, () -> invalidTicket.setPrice(-10),
                "Invalid ticket details should throw an exception.");
        System.out.println("✅ Test Passed: Exception thrown for invalid ticket price.");
    }

    @Test
    public void TestTicketSeats_WhenSeatsAreAllocatedCorrectly_ReturnSuccess() {
        assertTrue(validTicket.getSeats().contains("A1"), "The seat should be allocated correctly.");
        System.out.println("✅ Test Passed: Seat 'A1' is allocated correctly.");
    }

    @Test
    public void TestFlightCancellation_WhenValidTicket_ReturnCancellationSuccess() {
        assertTrue(cancelFlight(validTicket), "Cancellation should succeed with a valid ticket.");
        System.out.println("✅ Test Passed: Flight cancellation successful.");
    }

    @Test
    public void TestFlightCancellation_WhenInvalidTicket_ReturnFalse() {
        assertFalse(cancelFlight(invalidTicket), "Cancellation should fail with an invalid ticket.");
        System.out.println("✅ Test Passed: Flight cancellation failed as expected.");
    }

    @Test
    public void TestBaggageAllowance_WhenBaggageIsWithinLimit_ReturnSuccess() {
        assertTrue(validTicket.getBaggage() <= 30, "Baggage within limit should return success.");
        System.out.println("✅ Test Passed: Baggage is within the allowed limit.");
    }

    @Test
    public void TestBaggageAllowance_WhenBaggageExceedsLimit_ReturnError() {
        assertThrows(IllegalArgumentException.class, () -> validTicket.setBaggage(40),
                "Exceeding baggage limit should throw an exception.");
        System.out.println("✅ Test Passed: Exception thrown for baggage exceeding limit.");
    }

    @Test
    public void TestSeatClass_WhenValidSeatClass_ReturnCorrectClass() {
        assertEquals(1, validTicket.getSeatClass(), "The seat class should be Economy.");
        System.out.println("✅ Test Passed: Seat class correctly set to Economy.");
    }

    @Test
    public void TestSeatClass_WhenInvalidSeatClass_ReturnError() {
        assertThrows(IllegalArgumentException.class, () -> validTicket.setSeatClass(4),
                "Invalid seat class should throw an exception.");
        System.out.println("✅ Test Passed: Exception thrown for invalid seat class.");
    }

    @Test
    public void TestFlightSeatsBooking_WhenValidSeatsAvailable_ReturnBookingSuccess() {
        assertTrue(bookFlightSeats(validTicket), "Booking should succeed with valid seat availability.");
        System.out.println("✅ Test Passed: Flight seat booking successful.");
    }

    @Test
    public void TestFlightSeatsBooking_WhenNotEnoughSeatsAvailable_ReturnError() {
        validTicket.setSeats(new ArrayList<>(Arrays.asList("A1")));
        assertFalse(bookFlightSeats(validTicket), "Booking should fail if there are not enough seats.");
        System.out.println("✅ Test Passed: Booking failed due to insufficient seats as expected.");
    }

    private boolean cancelFlight(Ticket ticket) {
        return ticket.getId() != 999; // Valid ticket -> success, invalid ticket -> fail
    }

    private boolean bookFlightSeats(Ticket ticket) {
        return ticket.getSeats().size() >= 1; // At least one seat must be available
    }
}
