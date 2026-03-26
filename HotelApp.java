import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ---------------- ROOM CLASS ----------------
class Room {
    private int roomNumber;
    private boolean available;

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public void bookRoom() {
        available = false;
    }
}

// singleton // 
class Hotel {

    private static Hotel instance;   
    private List<Room> rooms;


    private Hotel() {
        rooms = new ArrayList<>();
        rooms.add(new Room(101));
        rooms.add(new Room(102));
        rooms.add(new Room(103));
        rooms.add(new Room(104));
    }

    public static Hotel getInstance() {
        if (instance == null) {
            instance = new Hotel();
        }
        return instance;
    }

    public void displayRooms() {
        System.out.println("\n------ Room List ------");
        for (Room room : rooms) {
            System.out.println("Room " + room.getRoomNumber() +
                    " | Available: " + room.isAvailable());
        }
    }

    public void bookRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                if (room.isAvailable()) {
                    room.bookRoom();
                    System.out.println("✅ Room " + roomNumber + " booked successfully!");
                } else {
                    System.out.println("❌ Room already booked!");
                }
                return;
            }
        }
        System.out.println("❌ Invalid room number!");
    }
}

public class HotelApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hotel hotel = Hotel.getInstance();  // Singleton used

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    hotel.displayRooms();
                    break;

                case 2:
                    System.out.print("Enter Room Number to Book: ");
                    int roomNumber = sc.nextInt();
                    hotel.bookRoom(roomNumber);
                    break;

                case 3:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}