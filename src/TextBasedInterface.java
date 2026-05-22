import java.util.Scanner;

/**
 * Console menu for users who prefer text-based interaction.
 */
class TextBasedInterface {
    public static void run() {
        run(new Scanner(System.in));
    }

    public static void run(Scanner sc) {
        SystemManager system = new SystemManager();
        system.loadData();

        while (true) {
            System.out.println("\n--- Text-Based Interface ---");
            System.out.println("1. Add Passenger");
            System.out.println("2. View All Passengers");
            System.out.println("3. Search Passenger by ID (Binary Search)");
            System.out.println("4. Update Passenger");
            System.out.println("5. Delete Passenger");
            System.out.println("6. Add Flight");
            System.out.println("7. View Flights");
            System.out.println("8. Search Flight by ID (Linear Search)");
            System.out.println("9. Update Flight");
            System.out.println("10. Delete Flight");
            System.out.println("11. Book Flight");
            System.out.println("12. View Reservations");
            System.out.println("13. Sort Passengers by Name (Merge Sort)");
            System.out.println("14. Sort Flights by Destination (Quick Sort)");
            System.out.println("15. Save and Exit");
            System.out.print("Choose option: ");

            int choice = readInt(sc);

            switch (choice) {
                case 1:
                    addPassenger(system, sc);
                    break;
                case 2:
                    system.displayPassengers();
                    break;
                case 3:
                    searchPassenger(system, sc);
                    break;
                case 4:
                    updatePassenger(system, sc);
                    break;
                case 5:
                    System.out.print("Enter passenger ID to delete: ");
                    System.out.println(system.deletePassenger(readInt(sc)));
                    break;
                case 6:
                    addFlight(system, sc);
                    break;
                case 7:
                    system.showFlights();
                    break;
                case 8:
                    searchFlight(system, sc);
                    break;
                case 9:
                    updateFlight(system, sc);
                    break;
                case 10:
                    System.out.print("Enter flight ID to delete: ");
                    System.out.println(system.deleteFlight(readInt(sc)));
                    break;
                case 11:
                    bookFlight(system, sc);
                    break;
                case 12:
                    system.showReservations();
                    break;
                case 13:
                    system.sortPassengersByNameMergeSort();
                    System.out.println("Passengers sorted by name using Merge Sort.");
                    system.displayPassengers();
                    break;
                case 14:
                    system.sortFlightsByDestinationQuickSort();
                    System.out.println("Flights sorted by destination using Quick Sort.");
                    system.showFlights();
                    break;
                case 15:
                    system.saveData();
                    System.out.println("Data saved. Returning to main menu.");
                    return;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }

    private static void addPassenger(SystemManager system, Scanner sc) {
        System.out.print("Enter passenger ID: ");
        int id = readInt(sc);
        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();
        System.out.println(system.addPassenger(id, name));
    }

    private static void updatePassenger(SystemManager system, Scanner sc) {
        System.out.print("Enter passenger ID: ");
        int id = readInt(sc);
        System.out.print("Enter new passenger name: ");
        String name = sc.nextLine();
        System.out.println(system.updatePassenger(id, name));
    }

    private static void searchPassenger(SystemManager system, Scanner sc) {
        System.out.print("Enter passenger ID: ");
        Passenger passenger = system.binarySearchPassengerById(readInt(sc));
        if (passenger == null) {
            System.out.println("Passenger not found.");
        } else {
            passenger.display();
        }
    }

    private static void addFlight(SystemManager system, Scanner sc) {
        System.out.print("Enter flight ID: ");
        int id = readInt(sc);
        System.out.print("Enter destination: ");
        String destination = sc.nextLine();
        System.out.print("Enter available seats: ");
        int seats = readInt(sc);
        System.out.println(system.addFlight(id, destination, seats));
    }

    private static void updateFlight(SystemManager system, Scanner sc) {
        System.out.print("Enter flight ID: ");
        int id = readInt(sc);
        System.out.print("Enter new destination: ");
        String destination = sc.nextLine();
        System.out.print("Enter new seats: ");
        int seats = readInt(sc);
        System.out.println(system.updateFlight(id, destination, seats));
    }

    private static void searchFlight(SystemManager system, Scanner sc) {
        System.out.print("Enter flight ID: ");
        Flight flight = system.findFlightByIdLinear(readInt(sc));
        if (flight == null) {
            System.out.println("Flight not found.");
        } else {
            flight.display();
        }
    }

    private static void bookFlight(SystemManager system, Scanner sc) {
        System.out.print("Enter passenger ID: ");
        int passengerId = readInt(sc);
        System.out.print("Enter flight ID: ");
        int flightId = readInt(sc);
        System.out.println(system.bookFlight(passengerId, flightId));
    }

    private static int readInt(Scanner sc) {
        while (true) {
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }
}
