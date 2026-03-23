/**
 * Hotel Booking Application
 * Demonstrates abstraction, inheritance, and polymorphism
 *
 * @author Pranav
 * @version 2.0
 */

abstract class Room {

    private int beds;
    private double size;
    private double price;

    public Room(int beds, double size, double price) {
        this.beds = beds;
        this.size = size;
        this.price = price;
    }

    public int getBeds() {
        return beds;
    }

    public double getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }

    public abstract String getRoomType();

    public void displayRoom() {
        System.out.println("Type: " + getRoomType());
        System.out.println("Beds: " + beds);
        System.out.println("Size: " + size);
        System.out.println("Price: " + price);
    }
}


// Single Room
class SingleRoom extends Room {

    public SingleRoom() {
        super(1, 200, 1000);
    }

    public String getRoomType() {
        return "Single Room";
    }
}


// Double Room
class DoubleRoom extends Room {

    public DoubleRoom() {
        super(2, 350, 2000);
    }

    public String getRoomType() {
        return "Double Room";
    }
}


// Suite Room
class SuiteRoom extends Room {

    public SuiteRoom() {
        super(3, 500, 5000);
    }

    public String getRoomType() {
        return "Suite Room";
    }
}



public class HotelBookingApp {

    public static void main(String[] args) {

        // Availability variables
        int singleAvailable = 5;
        int doubleAvailable = 3;
        int suiteAvailable = 2;

        // Polymorphism
        Room r1 = new SingleRoom();
        Room r2 = new DoubleRoom();
        Room r3 = new SuiteRoom();

        System.out.println("Room Details\n");

        r1.displayRoom();
        System.out.println("Available: " + singleAvailable);
        System.out.println();

        r2.displayRoom();
        System.out.println("Available: " + doubleAvailable);
        System.out.println();

        r3.displayRoom();
        System.out.println("Available: " + suiteAvailable);

        System.out.println("\nApplication Finished");
    }
}