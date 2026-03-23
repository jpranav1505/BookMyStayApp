/**
 * Hotel Booking Application
 * Use Case 5 - Booking Request Queue (FIFO)
 *
 * @author Pranav
 * @version 5.0
 */

import java.util.*;


// ---------- Room ----------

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
        System.out.println(getRoomType() +
                " Price: " + price);
    }
}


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
        availability.put("Suite", 2);
    }

    public int getAvailability(String type) {
        return availability.get(type);
    }
}


// ---------- Reservation ----------

class Reservation {

    private String guestName;
    private String roomType;

    public Reservation(String guestName,
                       String roomType) {

        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void display() {
        System.out.println(
                guestName + " requested " + roomType
        );
    }
}


// ---------- Booking Queue ----------

class BookingQueue {

    private Queue<Reservation> queue;

    public BookingQueue() {
        queue = new LinkedList<>();
    }

    // add request
    public void addRequest(Reservation r) {

        queue.add(r);

        System.out.println(
                "Added to queue: "
                        + r.getGuestName()
        );
    }

    // show queue
    public void showQueue() {

        System.out.println("\nQueue Status");

        for (Reservation r : queue) {
            r.display();
        }
    }
}


// ---------- Main ----------

public class HotelBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory =
                new RoomInventory();

        BookingQueue queue =
                new BookingQueue();

        // requests (no allocation yet)

        Reservation r1 =
                new Reservation(
                        "Pranav",
                        "Single"
                );

        Reservation r2 =
                new Reservation(
                        "Rahul",
                        "Suite"
                );

        Reservation r3 =
                new Reservation(
                        "Anu",
                        "Double"
                );

        queue.addRequest(r1);
        queue.addRequest(r2);
        queue.addRequest(r3);

        queue.showQueue();

        System.out.println(
                "\nRequests waiting for processing..."
        );
    }
}