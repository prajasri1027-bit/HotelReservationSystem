import java.util.Scanner;

public class HotelReservationSystem {
    static int totalRooms = 10;
    static boolean[] rooms = new boolean[totalRooms];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Reserve a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;

                case 2:
                    System.out.print("Enter room number (1-10): ");
                    int reserveRoom = sc.nextInt();

                    if (reserveRoom >= 1 && reserveRoom <= totalRooms) {
                        if (!rooms[reserveRoom - 1]) {
                            rooms[reserveRoom - 1] = true;
                            System.out.println("Room " + reserveRoom + " reserved successfully!");
                        } else {
                            System.out.println("Room already booked.");
                        }
                    } else {
                        System.out.println("Invalid room number.");
                    }
                    break;

                case 3:
                    System.out.print("Enter room number to cancel: ");
                    int cancelRoom = sc.nextInt();

                    if (cancelRoom >= 1 && cancelRoom <= totalRooms) {
                        if (rooms[cancelRoom - 1]) {
                            rooms[cancelRoom - 1] = false;
                            System.out.println("Reservation cancelled successfully!");
                        } else {
                            System.out.println("Room is not booked.");
                        }
                    } else {
                        System.out.println("Invalid room number.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Hotel Reservation System!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public static void viewRooms() {
        System.out.println("\nRoom Status:");
        for (int i = 0; i < totalRooms; i++) {
            System.out.println("Room " + (i + 1) + " : " +
                    (rooms[i] ? "Booked" : "Available"));
        }
    }
}