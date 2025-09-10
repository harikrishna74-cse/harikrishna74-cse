import java.util.Scanner;

public class MovieTicketBooking {

    static String[] movies = {"1. Avengers: Endgame", "2. Inception", "3. The Dark Knight"};
    static int[] availableSeats = {50, 40, 30}; // Initial seat availability for each movie

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice, tickets;

        System.out.println("=== Welcome to Movie Ticket Booking System ===");
        
        // Display movies
        while (true) {
            System.out.println("\nAvailable Movies:");
            for (int i = 0; i < movies.length; i++) {
                System.out.println(movies[i] + " - Available Seats: " + availableSeats[i]);
            }

            System.out.print("\nEnter movie number to book (1-3), or 0 to exit: ");
            choice = scanner.nextInt();

            if (choice == 0) {
                System.out.println("Thank you for visiting!");
                break;
            }

            if (choice < 1 || choice > movies.length) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            System.out.print("Enter number of tickets to book: ");
            tickets = scanner.nextInt();

            if (tickets <= 0) {
                System.out.println("Invalid number of tickets.");
            } else if (tickets > availableSeats[choice - 1]) {
                System.out.println("Sorry, not enough seats available.");
            } else {
                availableSeats[choice - 1] -= tickets;
                System.out.println("Booking confirmed for \"" + movies[choice - 1].substring(3) + "\"");
                System.out.println("Tickets booked: " + tickets);
                System.out.println("Seats remaining: " + availableSeats[choice - 1]);
            }
        }

        scanner.close();
    }
}
