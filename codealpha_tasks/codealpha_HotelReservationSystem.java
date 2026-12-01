
import java.util.Scanner;

public class HotelReservationSystem {

    static String[] roomTypes = {
        "Standard", "Deluxe", "Suite"
    };

    static double[] roomPrices = {
        1000, 2000, 3000
    };

    static int[] availableRooms = {
        5, 3, 2
    };

    static String customerName = "";
    static int bookedRoom = -1;
    static int bookedDays = 0;
    static int bookingId = 0;
    static int nextBookingId = 1001;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelBooking();
                    break;

                case 4:
                    viewBooking();
                    break;

                case 5:
                    System.out.println("Thank you for using our hotel!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    static void viewRooms() {

        System.out.println("\n----- AVAILABLE ROOMS -----");

        for (int i = 0; i < roomTypes.length; i++) {
            System.out.println(
                (i + 1) + ". " + roomTypes[i] +
                " - Rs." + roomPrices[i] +
                " per day - Available: " +
                availableRooms[i]
            );
        }
    }

    static void bookRoom() {

        if (bookingId != 0) {
            System.out.println("You already have an active booking!");
            return;
        }

        viewRooms();

        System.out.print("Enter room type number: ");
        int room = sc.nextInt();
        sc.nextLine();

        if (room < 1 || room > roomTypes.length) {
            System.out.println("Invalid room type!");
            return;
        }

        int index = room - 1;

        if (availableRooms[index] <= 0) {
            System.out.println("No rooms available!");
            return;
        }

        System.out.print("Enter customer name: ");
        customerName = sc.nextLine();

        if (customerName.trim().isEmpty()) {
            System.out.println("Customer name cannot be empty!");
            return;
        }

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        if (days <= 0) {
            System.out.println("Days must be greater than zero!");
            return;
        }

        bookedRoom = index;
        bookedDays = days;
        bookingId = nextBookingId++;

        availableRooms[index]--;

        double total = roomPrices[index] * days;

        System.out.println("\nRoom booked successfully!");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Room Type: " + roomTypes[index]);
        System.out.println("Total Amount: Rs." + total);
    }

    static void cancelBooking() {

        if (bookingId == 0) {
            System.out.println("No active booking found!");
            return;
        }

        System.out.println("Booking ID: " + bookingId);
        System.out.print("Enter booking ID to cancel: ");

        int id = sc.nextInt();

        if (id == bookingId) {

            availableRooms[bookedRoom]++;

            System.out.println("Booking cancelled successfully!");

            customerName = "";
            bookedRoom = -1;
            bookedDays = 0;
            bookingId = 0;

        } else {
            System.out.println("Invalid booking ID!");
        }
    }

    static void viewBooking() {

        if (bookingId == 0) {
            System.out.println("No active booking found!");
            return;
        }

        System.out.println("\n----- BOOKING DETAILS -----");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Type: " + roomTypes[bookedRoom]);
        System.out.println("Number of Days: " + bookedDays);

        double total = roomPrices[bookedRoom] * bookedDays;

        System.out.println("Total Amount: Rs." + total);
    }
}
