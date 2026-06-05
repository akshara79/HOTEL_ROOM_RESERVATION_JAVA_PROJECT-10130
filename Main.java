import java.util.Scanner;
// Interface
interface Service {
    double calculateBill(int days, double rate);
}
// Room Class (Encapsulation)
class Room {
    private int roomNumber;
    private String roomType;
    private double pricePerDay;
    private boolean isAvailable;
    public Room(int roomNumber, String roomType, double pricePerDay) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }
    // Getters
    public int getRoomNumber() {
        return roomNumber;
    }
    public String getRoomType() {
        return roomType;
    }
    public double getPricePerDay() {
        return pricePerDay;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    // Setter
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
// Hotel Class
class Hotel implements Service {
    private Room[][] rooms;
    public Hotel() {
        rooms = new Room[2][3];
        // Floor 1
        rooms[0][0] = new Room(101, "Single", 1000);
        rooms[0][1] = new Room(102, "Double", 1500);
        rooms[0][2] = new Room(103, "Deluxe", 2000);
        // Floor 2
        rooms[1][0] = new Room(201, "Single", 1000);
        rooms[1][1] = new Room(202, "Double", 1500);
        rooms[1][2] = new Room(203, "Deluxe", 2000);
    }
    // Book Room
    public void bookRoom(int floor, int roomIndex) {
        if (rooms[floor][roomIndex].isAvailable()) {
            rooms[floor][roomIndex].setAvailable(false);
            System.out.println("Room "
                    + rooms[floor][roomIndex].getRoomNumber()
                    + " booked successfully.");
        } else {
            System.out.println("Room already occupied.");
        }
    }
    // Cancel Booking
    public void cancelBooking(int floor, int roomIndex) {
        rooms[floor][roomIndex].setAvailable(true);

        System.out.println("Booking cancelled for Room "
                + rooms[floor][roomIndex].getRoomNumber());
    }
  // Display Rooms
    public void displayRooms() {
        System.out.println("\n===== ROOM STATUS =====");
        for (int i = 0; i < rooms.length; i++) {
            System.out.println("\nFloor " + (i + 1));
            for (int j = 0; j < rooms[i].length; j++) {
                Room r = rooms[i][j];
                System.out.println(
                        "Room " + r.getRoomNumber()
                        + " | Type: " + r.getRoomType()
                        + " | Price: " + r.getPricePerDay()
                        + " | Status: "
                        + (r.isAvailable() ? "Available" : "Occupied"));
            }
        }
    }
    // Billing Method
    @Override
    public double calculateBill(int days, double rate) {
        double total = days * rate;
        double serviceCharge = total * 0.10;
        return total + serviceCharge;
    }
    // Get Room Price
    public double getRoomPrice(int floor, int roomIndex) {
        return rooms[floor][roomIndex].getPricePerDay();
    }
}
// Main Class
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();
        int choice;
        do {
            System.out.println("\n===== HOTEL ROOM RESERVATION SYSTEM =====");
            System.out.println("1. Display Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Calculate Bill");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    hotel.displayRooms();
                    break;
                case 2:
                    System.out.print("Enter Floor (1-2): ");
                    int floor = sc.nextInt() - 1;
                    System.out.print("Enter Room Position (1-3): ");
                    int room = sc.nextInt() - 1;
                    hotel.bookRoom(floor, room);
                    break;
                case 3:
                    System.out.print("Enter Floor (1-2): ");
                    floor = sc.nextInt() - 1;
                    System.out.print("Enter Room Position (1-3): ");
                    room = sc.nextInt() - 1;
                    hotel.cancelBooking(floor, room);
                    break;
                case 4:
                    System.out.print("Enter Floor (1-2): ");
                    floor = sc.nextInt() - 1;
                    System.out.print("Enter Room Position (1-3): ");
                    room = sc.nextInt() - 1;
                    System.out.print("Enter Number of Days: ");
                    int days = sc.nextInt();
                    double rate = hotel.getRoomPrice(floor, room);
                    double bill = hotel.calculateBill(days, rate);
                    System.out.println("Total Bill = ₹" + bill);
                    break;
                case 5:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 5);
    }
}