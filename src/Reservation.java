/**
 * Links a passenger with a selected flight.
 */
class Reservation {
    private int reservationId;
    private Passenger passenger;
    private Flight flight;

    public Reservation(int reservationId, Passenger passenger, Flight flight) {
        this.reservationId = reservationId;
        this.passenger = passenger;
        this.flight = flight;
    }

    public int getReservationId() {
        return reservationId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void display() {
        System.out.println("Reservation ID: " + reservationId +
                ", Passenger: " + passenger.getName() +
                ", Flight: " + flight.getDestination());
    }

    public String toCsv() {
        return reservationId + "," + passenger.getId() + "," + flight.getFlightId();
    }
}
