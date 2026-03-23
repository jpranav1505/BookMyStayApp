/**
 * Hotel Booking Application
 * Demonstrates centralized inventory using HashMap
 *
 * @author Pranav
 * @version 3.0
 */

import java.util.HashMap;


// ---------- Room Abstract Class ----------
abstract class Room {

    private int beds;
    private double size;
    private double price;

    public Room(int beds, double size, double price) {
        this.beds = beds;
        this.size = size;
        this.price = price;
    }

    public abstract String getRoomType();

    public void displayRoom() {
        System.out.println("Type: " + getRoomType());
        System.out.println("Beds: " + beds);
        System.out.println("Size: " + size);
        System.out.println("Price: " + price);
    }
}


// ---------- Room Types ----------

class SingleRoom extends Room {

    public SingleRoom() {
        super(1, 200, 1000);
    }

    public String getRoomType() {
        return "Single";
    }
}

class DoubleRoom extends Room {

    public DoubleRoom() {
        super(2, 350, 2000);
    }

    public String getRoomType() {
        return "Double";
    }
}

class SuiteRoom extends Room {

    public SuiteRoom() {
        super(3, 500, 5000);
    }

    public String getRoomType() {
        return "Suite";
    }
}


// ---------- Inventory Class ----------

class RoomInventory {

    private HashMap<String, Integer> availability;

    // constructor
    public RoomInventory() {

        availability = new HashMap<>();

        availability.put("Single", 5);
        availability.put("Double", 3);
        availability.put("Suite", 2);
    }

    // get availability
    public int getAvailability(String type) {
        return availability.get(type);
    }

    // update availability
    public void updateAvailability(String type, int count) {
        availability.put(type, count);
    }

    // display inventory
    public void displayInventory() {

        System.out.println("\nInventory Status");

        for (String key : availability.keySet()) {
            System.out.println(key + " Rooms Available: " + availability.get(key));
        }
    }
}


// ---------- Main App ----------

public class HotelBookingApp {

    public static void main(String[] args) {

        Room r1 = new SingleRoom();
        Room r2 = new DoubleRoom();
        Room r3 = new SuiteRoom();

        RoomInventory inventory = new RoomInventory();

        System.out.println("Room Details\n");
        displayRoom();
        System.out.println("Available: " +
                inventory.getAvailability(r1.getRoomType()));
        System.out.println();

        r2.displayRoom();
        System.out.println("Available: " +
                inventory.getAvailability(r2.getRoomType()));
        System.out.println();

        r3.displayRoom();
        System.out.println("Available: " +
                inventory.getAvailability(r3.getRoomType()));

        inventory.displayInventory();

    }
}
        r1.