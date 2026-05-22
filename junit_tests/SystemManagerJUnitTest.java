import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * JUnit 4 test cases for Assessment 4.
 * These tests validate core SystemManager methods used by both the GUI and TBI.
 */
public class SystemManagerJUnitTest {
    private SystemManager manager;

    @Before
    public void setUp() {
        manager = new SystemManager("test_passengers.csv", "test_flights.csv", "test_reservations.csv");
        manager.getPassengers().clear();
        manager.getFlights().clear();
        manager.getReservations().clear();
    }

    @Test
    public void testAddPassenger() {
        String result = manager.addPassenger(1, "Alice");
        assertEquals("Passenger added successfully.", result);
        assertEquals(1, manager.getPassengers().size());
        assertEquals("Alice", manager.getPassengers().get(0).getName());
    }

    @Test
    public void testBinarySearchPassengerById() {
        manager.addPassenger(3, "Charlie");
        manager.addPassenger(1, "Alice");
        manager.addPassenger(2, "Bob");

        Passenger found = manager.binarySearchPassengerById(2);
        assertNotNull(found);
        assertEquals("Bob", found.getName());
    }

    @Test
    public void testSortPassengersByNameMergeSort() {
        manager.addPassenger(3, "Charlie");
        manager.addPassenger(1, "Alice");
        manager.addPassenger(2, "Bob");

        manager.sortPassengersByNameMergeSort();
        assertEquals("Alice", manager.getPassengers().get(0).getName());
        assertEquals("Bob", manager.getPassengers().get(1).getName());
        assertEquals("Charlie", manager.getPassengers().get(2).getName());
    }

    @Test
    public void testBookFlight() {
        manager.addPassenger(1, "Alice");
        manager.addFlight(100, "Sydney", 2);

        String result = manager.bookFlight(1, 100);
        assertTrue(result.startsWith("Booking successful"));
        assertEquals(1, manager.getReservations().size());
        assertEquals(1, manager.getFlights().get(0).getSeats());
        assertEquals(10, manager.getPassengers().get(0).getPoints());
    }
}
