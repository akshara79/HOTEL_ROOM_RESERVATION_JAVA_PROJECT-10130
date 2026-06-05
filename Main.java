import java.util.ArrayList;
import java.util.Scanner;
// Interface
interface Service {
    double calculateBill(int days, double rate);
}
// Parent Class (Inheritance)
class Person {
    private String name;
    Person(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
// Child Class (Inheritance)
class Customer extends Person {
    private int customerId;
    Customer(String name, int customerId) {
        super(name);
        this.customerId = customerId;
    }
    public int getCustomerId() {
        return customerId;
    }
}
// Room Class (Encapsulation)
class Room {
    private int roomNumber;
    private String roomType;
    private double price;
    private boolean isAvailable;
    // Default Constructor
    Room() {
        roomNumber = 0;
        roomType = "None";
        price = 0;
        isAvailable = true;
    }
    // Parameterized Constructor
    Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.isAvailable = true;
    }
    // Copy Constructor
    Room(Room r) {
        this.roomNumber = r.roomNumber;
        this.roomType = r.roomType;
        this.price = r.price;
        this.isAvailable = r.isAvailable;
    }
    // Getters and Setters
    public int getRoomNumber() {
        return roomNumber;
    }
    public String getRoomType() {
        return roomType;
    }
    public double getPrice() {
        return price;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
// Hotel Class
class Hotel implements Service {
    ArrayList<Room> rooms = new ArrayList<>();
    Hotel() {
        rooms.add(new Room(101, "Single", 1000));
        rooms.add(new Room(102, "Double", 2000));
        rooms.add(new Room(103, "Deluxe", 3000));
    }
    void displayRooms() {
        System.out.println("\nRoom Details:");
        for (Room r : rooms) {
            System.out.println(
                    "Room No: " + r.getRoomNumber() +
                    " | Type: " + r.getRoomType() +
                    " | Price: " + r.getPrice() +
                    " | Available: " + r.isAvailable());
        }
    }
    void bookRoom(int roomNo) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNo) {
                if (r.isAvailable()) {
                    r.setAvailable(false);
                    System.out.println("Room Booked Successfully!");
                } else {
                    System.out.println("Room Already Booked!");
                }
                return;
            }
        }
        System.out.println("Room Not Found!");
    }
    void cancelRoom(int roomNo) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNo) {
                r.setAvailable(true);
                System.out.println("Booking Cancelled!");
                return;
            }
        }
        System.out.println("Room Not Found!");
    }
    @Override
    public double calculateBill(int days, double rate) {
        double total = days * rate;
        double tax = total * 0.10;
        return total + tax;
    }
}
// Main Class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();
        // Inheritance Demo
        Customer c1 = new Customer("Akshara", 101);
        System.out.println("Customer Name: " + c1.getName());
        System.out.println("Customer ID: " + c1.getCustomerId());
        int choice;
        do {
            System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. Display Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Room");
            System.out.println("4. Calculate Bill");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    hotel.displayRooms();
                    break;

                case 2:
                    System.out.print("Enter Room Number: ");
                    int roomNo = sc.nextInt();
                    hotel.bookRoom(roomNo);
                    break;

                case 3:
                    System.out.print("Enter Room Number: ");
                    roomNo = sc.nextInt();
                    hotel.cancelRoom(roomNo);
                    break;

                case 4:
                    System.out.print("Enter Days: ");
                    int days = sc.nextInt();

                    System.out.print("Enter Rate: ");
                    double rate = sc.nextDouble();

                    double bill = hotel.calculateBill(days, rate);

                    System.out.println("Total Bill (including 10% tax): " + bill);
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