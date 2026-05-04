import java.util.Scanner;

public class MovieBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] seats = {
            {'O', 'O', 'O', 'O', 'O'},
            {'O', 'O', 'O', 'O', 'O'},
            {'O', 'O', 'O', 'O', 'O'},
            {'O', 'O', 'O', 'O', 'O'},
            {'O', 'O', 'O', 'O', 'O'}
        };
        while (true) {
            System.out.println("\n--- MOVIE TICKET BOOKING ---");
            displaySeats(seats);
            System.out.println("1. Book Seat\n2. Cancel Booking\n3. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            if (choice == 3) break;
            System.out.print("Enter Row (0-4): ");
            int r = sc.nextInt();
            System.out.print("Enter Col (0-4): ");
            int c = sc.nextInt();
            if (r < 0 || r > 4 || c < 0 || c > 4) {
                System.out.println("Error: Invalid coordinates! Please stay within 0-4.");
                continue;
            }
            if (choice == 1) { // Booking Logic
                if (seats[r][c] == 'X') {
                    System.out.println("DOUBLE BOOKING ERROR: Seat is already taken!");
                } else {
                    seats[r][c] = 'X';
                    double basePrice = 12.50;
                    double taxRate = 0.15; // 15% tax
                    double total = basePrice + (basePrice * taxRate);                   
                    System.out.println("\nSuccessfully booked seat at [" + r + "," + c + "]");
                    printReceipt("Interstellar", r, c, basePrice, total);
                }
            } else if (choice == 2) { 
                if (seats[r][c] == 'O') {
                    System.out.println("Error: This seat is already empty.");
                } else {
                    seats[r][c] = 'O';
                    System.out.println("Booking cancelled for seat [" + r + "," + c + "]");
                }
            }
        }
        System.out.println("Thank you for using the system!");
    }
    static void displaySeats(char[][] seats) {
        System.out.println("  0 1 2 3 4 (Columns)");
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 5; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }
    static void printReceipt(String movie, int r, int c, double price, double total) {
        System.out.println("\n--------------------------");
        System.out.println("|      MOVIE TICKET      |");
        System.out.println("--------------------------");
        System.out.printf("| Movie: %-15s |\n", movie);
        System.out.printf("| Seat:  Row %d, Col %d  |\n", r, c);
        System.out.printf("| Price: $%-14.2f |\n", price);
        System.out.printf("| Total: $%-14.2f |\n", total);
        System.out.println("--------------------------");
    }
}