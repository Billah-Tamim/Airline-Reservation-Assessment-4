import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Swing GUI for Assessment 4.
 */
class AirlineReservationGUI extends JFrame {
    private final SystemManager system = new SystemManager();

    private final DefaultTableModel passengerModel = new DefaultTableModel(new String[]{"ID", "Name", "Reward Points"}, 0);
    private final DefaultTableModel flightModel = new DefaultTableModel(new String[]{"Flight ID", "Destination", "Seats"}, 0);
    private final DefaultTableModel reservationModel = new DefaultTableModel(new String[]{"Reservation ID", "Passenger", "Flight"}, 0);

    private final JTextField passengerIdField = new JTextField(8);
    private final JTextField passengerNameField = new JTextField(15);
    private final JTextField flightIdField = new JTextField(8);
    private final JTextField destinationField = new JTextField(15);
    private final JTextField seatsField = new JTextField(8);
    private final JTextField bookingPassengerIdField = new JTextField(8);
    private final JTextField bookingFlightIdField = new JTextField(8);

    public AirlineReservationGUI() {
        setTitle("Airline Reservation System - Assessment 4");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        system.loadData();

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Passengers", createPassengerPanel());
        tabs.add("Flights", createFlightPanel());
        tabs.add("Reservations", createReservationPanel());
        add(tabs);

        refreshAllTables();
    }

    private JPanel createPassengerPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JTable table = new JTable(passengerModel);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("Passenger ID:"));
        form.add(passengerIdField);
        form.add(new JLabel("Name:"));
        form.add(passengerNameField);

        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search ID");
        JButton sortButton = new JButton("Sort by Name");
        JButton saveButton = new JButton("Save");

        form.add(addButton);
        form.add(updateButton);
        form.add(deleteButton);
        form.add(searchButton);
        form.add(sortButton);
        form.add(saveButton);
        panel.add(form, BorderLayout.SOUTH);

        addButton.addActionListener(e -> showMessage(system.addPassenger(readInt(passengerIdField), passengerNameField.getText())));
        updateButton.addActionListener(e -> showMessage(system.updatePassenger(readInt(passengerIdField), passengerNameField.getText())));
        deleteButton.addActionListener(e -> showMessage(system.deletePassenger(readInt(passengerIdField))));
        searchButton.addActionListener(e -> {
            Passenger p = system.binarySearchPassengerById(readInt(passengerIdField));
            if (p == null) {
                showMessage("Passenger not found.");
            } else {
                passengerNameField.setText(p.getName());
                showMessage("Found by Binary Search: " + p);
            }
            refreshAllTables();
        });
        sortButton.addActionListener(e -> {
            system.sortPassengersByNameMergeSort();
            refreshAllTables();
            JOptionPane.showMessageDialog(this, "Passengers sorted by name using Merge Sort.");
        });
        saveButton.addActionListener(e -> {
            system.saveData();
            JOptionPane.showMessageDialog(this, "Data saved successfully.");
        });

        return panel;
    }

    private JPanel createFlightPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JTable table = new JTable(flightModel);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("Flight ID:"));
        form.add(flightIdField);
        form.add(new JLabel("Destination:"));
        form.add(destinationField);
        form.add(new JLabel("Seats:"));
        form.add(seatsField);

        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search ID");
        JButton sortButton = new JButton("Sort Destination");
        JButton saveButton = new JButton("Save");

        form.add(addButton);
        form.add(updateButton);
        form.add(deleteButton);
        form.add(searchButton);
        form.add(sortButton);
        form.add(saveButton);
        panel.add(form, BorderLayout.SOUTH);

        addButton.addActionListener(e -> showMessage(system.addFlight(readInt(flightIdField), destinationField.getText(), readInt(seatsField))));
        updateButton.addActionListener(e -> showMessage(system.updateFlight(readInt(flightIdField), destinationField.getText(), readInt(seatsField))));
        deleteButton.addActionListener(e -> showMessage(system.deleteFlight(readInt(flightIdField))));
        searchButton.addActionListener(e -> {
            Flight f = system.findFlightByIdLinear(readInt(flightIdField));
            if (f == null) {
                showMessage("Flight not found.");
            } else {
                destinationField.setText(f.getDestination());
                seatsField.setText(String.valueOf(f.getSeats()));
                showMessage("Found by Linear Search: " + f);
            }
            refreshAllTables();
        });
        sortButton.addActionListener(e -> {
            system.sortFlightsByDestinationQuickSort();
            refreshAllTables();
            JOptionPane.showMessageDialog(this, "Flights sorted by destination using Quick Sort.");
        });
        saveButton.addActionListener(e -> {
            system.saveData();
            JOptionPane.showMessageDialog(this, "Data saved successfully.");
        });

        return panel;
    }

    private JPanel createReservationPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JTable table = new JTable(reservationModel);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("Passenger ID:"));
        form.add(bookingPassengerIdField);
        form.add(new JLabel("Flight ID:"));
        form.add(bookingFlightIdField);

        JButton bookButton = new JButton("Book Flight");
        JButton saveButton = new JButton("Save");
        form.add(bookButton);
        form.add(saveButton);
        panel.add(form, BorderLayout.SOUTH);

        bookButton.addActionListener(e -> showMessage(system.bookFlight(readInt(bookingPassengerIdField), readInt(bookingFlightIdField))));
        saveButton.addActionListener(e -> {
            system.saveData();
            JOptionPane.showMessageDialog(this, "Data saved successfully.");
        });
        return panel;
    }

    private void showMessage(String message) {
        refreshAllTables();
        JOptionPane.showMessageDialog(this, message);
    }

    private void refreshAllTables() {
        refreshPassengers();
        refreshFlights();
        refreshReservations();
    }

    private void refreshPassengers() {
        passengerModel.setRowCount(0);
        for (Passenger p : system.getPassengers()) {
            passengerModel.addRow(new Object[]{p.getId(), p.getName(), p.getPoints()});
        }
    }

    private void refreshFlights() {
        flightModel.setRowCount(0);
        for (Flight f : system.getFlights()) {
            flightModel.addRow(new Object[]{f.getFlightId(), f.getDestination(), f.getSeats()});
        }
    }

    private void refreshReservations() {
        reservationModel.setRowCount(0);
        for (Reservation r : system.getReservations()) {
            reservationModel.addRow(new Object[]{r.getReservationId(), r.getPassenger().getName(), r.getFlight().getDestination()});
        }
    }

    private int readInt(JTextField field) {
        try {
            return Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number in the highlighted numeric field.");
            field.requestFocus();
            throw e;
        }
    }
}
