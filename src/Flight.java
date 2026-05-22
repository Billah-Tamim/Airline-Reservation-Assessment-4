/**
 * Represents a flight record in the airline reservation system.
 */
class Flight {
    private int flightId;
    private String destination;
    private int seats;

    public Flight(int flightId, String destination, int seats) {
        this.flightId = flightId;
        this.destination = destination;
        this.seats = seats;
    }

    public int getFlightId() {
        return flightId;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = Math.max(0, seats);
    }

    public boolean bookSeat() {
        if (seats > 0) {
            seats--;
            return true;
        }
        return false;
    }

    public void display() {
        System.out.println("Flight ID: " + flightId + ", Destination: " + destination + ", Seats: " + seats);
    }

    public String toCsv() {
        return flightId + "," + escape(destination) + "," + seats;
    }

    private String escape(String value) {
        return value.replace(",", " ").trim();
    }

    @Override
    public String toString() {
        return flightId + " - " + destination + " (" + seats + " seats)";
    }
}
