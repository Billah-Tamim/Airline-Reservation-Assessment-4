import javax.swing.SwingUtilities;
import java.util.Scanner;

/**
 * Entry point. Allows the user to choose GUI or text-based interface.
 */
public class Main {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("gui")) {
            launchGui();
            return;
        }

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Airline Reservation System ===");
            System.out.println("1. Start Text-Based Interface");
            System.out.println("2. Start Graphical User Interface");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            String choice = sc.nextLine().trim();
            if (choice.equals("1")) {
                TextBasedInterface.run(sc);
            } else if (choice.equals("2")) {
                launchGui();
                return;
            } else if (choice.equals("3")) {
                System.out.println("Goodbye.");
                return;
            } else {
                System.out.println("Invalid choice. Please enter 1, 2 or 3.");
            }
        }
    }

    private static void launchGui() {
        SwingUtilities.invokeLater(() -> {
            AirlineReservationGUI gui = new AirlineReservationGUI();
            gui.setVisible(true);
        });
    }
}
