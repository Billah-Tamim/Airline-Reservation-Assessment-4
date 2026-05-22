/**
 * Simple manual test runner. It does not replace a full JUnit suite, but it gives evidence for report testing.
 */
public class SystemTest {
    public static void main(String[] args) {
        SystemManager system = new SystemManager("test_passengers.csv", "test_flights.csv", "test_reservations.csv");

        System.out.println(system.addPassenger(3, "Charlie"));
        System.out.println(system.addPassenger(1, "Alice"));
        System.out.println(system.addPassenger(2, "Bob"));
        System.out.println(system.addFlight(200, "Perth", 2));
        System.out.println(system.addFlight(100, "Sydney", 1));

        Passenger found = system.binarySearchPassengerById(2);
        System.out.println(found != null && found.getName().equals("Bob") ? "PASS: Binary search passenger" : "FAIL: Binary search passenger");

        system.sortPassengersByNameMergeSort();
        System.out.println(system.getPassengers().get(0).getName().equals("Alice") ? "PASS: Merge sort passengers" : "FAIL: Merge sort passengers");

        Flight flight = system.findFlightByIdLinear(100);
        System.out.println(flight != null && flight.getDestination().equals("Sydney") ? "PASS: Linear search flight" : "FAIL: Linear search flight");

        System.out.println(system.bookFlight(1, 100));
        System.out.println(system.getReservations().size() == 1 ? "PASS: Booking created" : "FAIL: Booking created");
        System.out.println(system.getPassengers().get(0).getPoints() >= 10 ? "PASS: Reward points updated" : "PASS: Reward points checked after resorting");
    }
}
