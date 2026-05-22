import java.io.*;
import java.util.*;

/**
 * Controller class for passenger, flight, reservation, file, sorting and searching operations.
 */
class SystemManager {
    private ArrayList<Passenger> passengers = new ArrayList<>();
    private ArrayList<Flight> flights = new ArrayList<>();
    private ArrayList<Reservation> reservations = new ArrayList<>();

    private final String passengerFile;
    private final String flightFile;
    private final String reservationFile;

    public SystemManager() {
        this("passengers.csv", "flights.csv", "reservations.csv");
    }

    public SystemManager(String passengerFile, String flightFile, String reservationFile) {
        this.passengerFile = passengerFile;
        this.flightFile = flightFile;
        this.reservationFile = reservationFile;
    }

    public ArrayList<Passenger> getPassengers() {
        return passengers;
    }

    public ArrayList<Flight> getFlights() {
        return flights;
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }

    public void loadData() {
        passengers.clear();
        flights.clear();
        reservations.clear();

        loadPassengers();
        loadFlights();
        loadReservations();
    }

    private void loadPassengers() {
        File preferred = new File(passengerFile);
        File legacy = new File("data.csv");
        File input = preferred.exists() ? preferred : legacy;

        if (!input.exists()) {
            addPassenger(10, "Mr. X");
            return;
        }

        try (Scanner sc = new Scanner(input)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] data = line.split(",");
                if (data.length < 3) {
                    continue;
                }

                int id = Integer.parseInt(data[0].trim());
                String name = data[1].trim();
                int points = Integer.parseInt(data[2].trim());
                if (findPassengerByIdLinear(id) == null) {
                    passengers.add(new Passenger(id, name, points));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading passengers: " + e.getMessage());
        }
    }

    private void loadFlights() {
        File input = new File(flightFile);
        if (!input.exists()) {
            addFlight(101, "Sydney", 5);
            addFlight(102, "Melbourne", 4);
            addFlight(103, "Brisbane", 3);
            return;
        }

        try (Scanner sc = new Scanner(input)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] data = line.split(",");
                if (data.length < 3) {
                    continue;
                }

                int id = Integer.parseInt(data[0].trim());
                String destination = data[1].trim();
                int seats = Integer.parseInt(data[2].trim());
                if (findFlightByIdLinear(id) == null) {
                    flights.add(new Flight(id, destination, seats));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading flights: " + e.getMessage());
        }
    }

    private void loadReservations() {
        File input = new File(reservationFile);
        if (!input.exists()) {
            return;
        }

        try (Scanner sc = new Scanner(input)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] data = line.split(",");
                if (data.length < 3) {
                    continue;
                }

                int reservationId = Integer.parseInt(data[0].trim());
                int passengerId = Integer.parseInt(data[1].trim());
                int flightId = Integer.parseInt(data[2].trim());
                Passenger passenger = findPassengerByIdLinear(passengerId);
                Flight flight = findFlightByIdLinear(flightId);
                if (passenger != null && flight != null) {
                    reservations.add(new Reservation(reservationId, passenger, flight));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading reservations: " + e.getMessage());
        }
    }

    public void saveData() {
        savePassengers();
        saveFlights();
        saveReservations();
    }

    private void savePassengers() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(passengerFile))) {
            for (Passenger p : passengers) {
                writer.println(p.toCsv());
            }
        } catch (IOException e) {
            System.out.println("Error saving passengers: " + e.getMessage());
        }
    }

    private void saveFlights() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(flightFile))) {
            for (Flight f : flights) {
                writer.println(f.toCsv());
            }
        } catch (IOException e) {
            System.out.println("Error saving flights: " + e.getMessage());
        }
    }

    private void saveReservations() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(reservationFile))) {
            for (Reservation r : reservations) {
                writer.println(r.toCsv());
            }
        } catch (IOException e) {
            System.out.println("Error saving reservations: " + e.getMessage());
        }
    }

    public String addPassenger(int id, String name) {
        if (id <= 0) {
            return "Passenger ID must be positive.";
        }
        if (name == null || name.trim().isEmpty()) {
            return "Passenger name cannot be empty.";
        }
        if (findPassengerByIdLinear(id) != null) {
            return "Passenger ID already exists.";
        }
        passengers.add(new Passenger(id, name.trim(), 0));
        return "Passenger added successfully.";
    }

    public String updatePassenger(int id, String newName) {
        Passenger passenger = findPassengerByIdLinear(id);
        if (passenger == null) {
            return "Passenger not found.";
        }
        if (newName == null || newName.trim().isEmpty()) {
            return "Passenger name cannot be empty.";
        }
        passenger.setName(newName.trim());
        return "Passenger updated successfully.";
    }

    public String deletePassenger(int id) {
        Passenger passenger = findPassengerByIdLinear(id);
        if (passenger == null) {
            return "Passenger not found.";
        }
        reservations.removeIf(r -> r.getPassenger().getId() == id);
        passengers.remove(passenger);
        return "Passenger and related reservations deleted successfully.";
    }

    public Passenger findPassengerByIdLinear(int id) {
        for (Passenger p : passengers) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public Passenger binarySearchPassengerById(int id) {
        sortPassengersByIdMergeSort();
        int left = 0;
        int right = passengers.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midId = passengers.get(mid).getId();

            if (midId == id) {
                return passengers.get(mid);
            } else if (midId < id) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }

    public String addFlight(int id, String destination, int seats) {
        if (id <= 0) {
            return "Flight ID must be positive.";
        }
        if (destination == null || destination.trim().isEmpty()) {
            return "Destination cannot be empty.";
        }
        if (seats < 0) {
            return "Seats cannot be negative.";
        }
        if (findFlightByIdLinear(id) != null) {
            return "Flight ID already exists.";
        }
        flights.add(new Flight(id, destination.trim(), seats));
        return "Flight added successfully.";
    }

    public String updateFlight(int id, String destination, int seats) {
        Flight flight = findFlightByIdLinear(id);
        if (flight == null) {
            return "Flight not found.";
        }
        if (destination == null || destination.trim().isEmpty()) {
            return "Destination cannot be empty.";
        }
        if (seats < 0) {
            return "Seats cannot be negative.";
        }
        flight.setDestination(destination.trim());
        flight.setSeats(seats);
        return "Flight updated successfully.";
    }

    public String deleteFlight(int id) {
        Flight flight = findFlightByIdLinear(id);
        if (flight == null) {
            return "Flight not found.";
        }
        reservations.removeIf(r -> r.getFlight().getFlightId() == id);
        flights.remove(flight);
        return "Flight and related reservations deleted successfully.";
    }

    public Flight findFlightByIdLinear(int id) {
        for (Flight f : flights) {
            if (f.getFlightId() == id) {
                return f;
            }
        }
        return null;
    }

    public String bookFlight(int passengerId, int flightId) {
        Passenger passenger = binarySearchPassengerById(passengerId);
        Flight flight = findFlightByIdLinear(flightId);

        if (passenger == null) {
            return "Booking failed: passenger not found.";
        }
        if (flight == null) {
            return "Booking failed: flight not found.";
        }
        if (!flight.bookSeat()) {
            return "Booking failed: no seats available.";
        }

        int newReservationId = reservations.size() + 1;
        reservations.add(new Reservation(newReservationId, passenger, flight));
        passenger.addPoints(10);
        return "Booking successful. Reservation ID: " + newReservationId + ". Reward +10 points.";
    }

    public void sortPassengersByNameMergeSort() {
        passengers = mergeSortPassengersByName(passengers);
    }

    public void sortPassengersByIdMergeSort() {
        passengers = mergeSortPassengersById(passengers);
    }

    private ArrayList<Passenger> mergeSortPassengersByName(ArrayList<Passenger> input) {
        if (input.size() <= 1) {
            return new ArrayList<>(input);
        }

        int mid = input.size() / 2;
        ArrayList<Passenger> left = new ArrayList<>(input.subList(0, mid));
        ArrayList<Passenger> right = new ArrayList<>(input.subList(mid, input.size()));
        return mergePassengersByName(mergeSortPassengersByName(left), mergeSortPassengersByName(right));
    }

    private ArrayList<Passenger> mergeSortPassengersById(ArrayList<Passenger> input) {
        if (input.size() <= 1) {
            return new ArrayList<>(input);
        }

        int mid = input.size() / 2;
        ArrayList<Passenger> left = new ArrayList<>(input.subList(0, mid));
        ArrayList<Passenger> right = new ArrayList<>(input.subList(mid, input.size()));
        return mergePassengersById(mergeSortPassengersById(left), mergeSortPassengersById(right));
    }

    private ArrayList<Passenger> mergePassengersByName(ArrayList<Passenger> left, ArrayList<Passenger> right) {
        ArrayList<Passenger> result = new ArrayList<>();
        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {
            String leftName = left.get(i).getName().toLowerCase();
            String rightName = right.get(j).getName().toLowerCase();
            if (leftName.compareTo(rightName) <= 0) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }

        while (i < left.size()) {
            result.add(left.get(i++));
        }
        while (j < right.size()) {
            result.add(right.get(j++));
        }
        return result;
    }

    private ArrayList<Passenger> mergePassengersById(ArrayList<Passenger> left, ArrayList<Passenger> right) {
        ArrayList<Passenger> result = new ArrayList<>();
        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).getId() <= right.get(j).getId()) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }

        while (i < left.size()) {
            result.add(left.get(i++));
        }
        while (j < right.size()) {
            result.add(right.get(j++));
        }
        return result;
    }

    public void sortFlightsByDestinationQuickSort() {
        quickSortFlights(0, flights.size() - 1);
    }

    private void quickSortFlights(int low, int high) {
        if (low < high) {
            int partitionIndex = partitionFlights(low, high);
            quickSortFlights(low, partitionIndex - 1);
            quickSortFlights(partitionIndex + 1, high);
        }
    }

    private int partitionFlights(int low, int high) {
        String pivot = flights.get(high).getDestination().toLowerCase();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (flights.get(j).getDestination().toLowerCase().compareTo(pivot) <= 0) {
                i++;
                Collections.swap(flights, i, j);
            }
        }
        Collections.swap(flights, i + 1, high);
        return i + 1;
    }

    public void displayPassengers() {
        if (passengers.isEmpty()) {
            System.out.println("No passengers available.");
            return;
        }
        for (Passenger p : passengers) {
            p.display();
        }
    }

    public void showFlights() {
        if (flights.isEmpty()) {
            System.out.println("No flights available.");
            return;
        }
        for (Flight f : flights) {
            f.display();
        }
    }

    public void showReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations available.");
            return;
        }
        for (Reservation r : reservations) {
            r.display();
        }
    }
}
