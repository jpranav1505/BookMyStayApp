/**
 * Hotel Booking Application
 * Use Case 4 - Search available rooms without modifying state
 *
 * @author Pranav
 * @version 4.0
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

    public double getPrice() {
        return price;
    }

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


// ---------- Inventory ----------

class RoomInventory {

    private HashMap<String, Integer> availability;

    public RoomInventory() {

        availability = new HashMap<>();

        availability.put("Single", 5);
        availability.put("Double", 3);
        availability.put("Suite", 0); // example unavailable
    }

    public int getAvailability(String type) {
        return availability.get(type);
    }

    public HashMap<String, Integer> getAll() {
        return availability;
    }
}


// ---------- Search Service ----------

class SearchService {

    private RoomInventory inventory;

    public SearchService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    public void searchAvailableRooms() {

        System.out.println("\nAvailable Rooms\n");

        Room[] rooms = {
                new SingleRoom(),
                new DoubleRoom(),
                new SuiteRoom()
        };

        for (Room r : rooms) {

            int count =
                    inventory.getAvailability(r.getRoomType());

            // defensive check
            if (count > 0) {

                r.displayRoom();
                System.out.println("Available: " + count);
                System.out.println();
            }
        }
    }
}


// ---------- Main ----------

public class HotelBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory =
                new RoomInventory();

        SearchService search =
                new SearchService(inventory);

        search.searchAvailableRooms();

        // inventory not modified
        System.out.println("Search finished.");
    }
}