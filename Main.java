import java.util.Scanner;

interface Service {
    double calculateBill(int days, double rate);
}

class Room {
    int roomNumber;
    String roomType;
    double price;
    boolean isAvailable;

    // default constructor
    Room() {
        roomNumber = 0;
        roomType = "None";
        price = 0;
        isAvailable = true;
    }

    // parameterized constructor
    Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.isAvailable = true;
    }

    // copy constructor
    Room(Room r) {
        this.roomNumber = r.roomNumber;
        this.roomType = r.roomType;
        this.price = r.price;
        this.isAvailable = r.isAvailable;
    }
}

class Hotel implements Service {

    Room r1 = new Room(101, "Single", 1000);
    Room r2 = new Room(102, "Double", 2000);

    void bookRoom(int num) {
        if (num == r1.roomNumber && r1.isAvailable) {
            r1.isAvailable = false;
            System.out.println("Room 101 booked");
        } else if (num == r2.roomNumber && r2.isAvailable) {
            r2.isAvailable = false;
            System.out.println("Room 102 booked");
        } else {
            System.out.println("Not Available");
        }
    }

    void cancelRoom(int num) {
        if (num == r1.roomNumber) {
            r1.isAvailable = true;
            System.out.println("Room 101 cancelled");
        } else if (num == r2.roomNumber) {
            r2.isAvailable = true;
            System.out.println("Room 102 cancelled");
        }
    }

    public double calculateBill(int days, double rate) {
        double total = days * rate;
        double tax = total * 0.1;
        return total + tax;
    }

    void display() {
        System.out.println("101 Single Available: " + r1.isAvailable);
        System.out.println("102 Double Available: " + r2.isAvailable);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hotel h = new Hotel();
        int ch;

        do {
            System.out.println("1.Display 2.Book 3.Cancel 4.Bill 5.Exit");
            ch = sc.nextInt();

            if (ch == 1) {
                h.display();
            } else if (ch == 2) {
                System.out.println("Enter room number:");
                int r = sc.nextInt();
                h.bookRoom(r);
            } else if (ch == 3) {
                System.out.println("Enter room number:");
                int r = sc.nextInt();
                h.cancelRoom(r);
            } else if (ch == 4) {
                System.out.println("Days:");
                int d = sc.nextInt();
                System.out.println("Rate:");
                double rate = sc.nextDouble();

                double bill = h.calculateBill(d, rate);
                System.out.println("Bill = " + bill);
            }

        } while (ch != 5);
    }
}