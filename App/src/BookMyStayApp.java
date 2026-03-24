/**
 * UC6 - Reservation Confirmation & Room Allocation
 * Ensures safe allocation without double booking
 *
 * @author Pranav
 * @version 6.0
 */

import java.util.*;


// ---------------- Reservation ----------------

class Reservation {

    private String guestName;
    private String roomType;

    public Reservation(String g, String r) {
        guestName = g;
        roomType = r;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}


// ---------------- Queue ----------------

class BookingQueue {

    private Queue<Reservation> queue;

    public BookingQueue() {
        queue = new LinkedList<>();
    }

    public void addRequest(Reservation r) {
        queue.add(r);
    }

    public Reservation nextRequest() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}


// ---------------- Inventory Service ----------------

class RoomInventory {

    private HashMap<String, Integer> availability;

    public RoomInventory() {

        availability = new HashMap<>();

        availability.put("Single", 2);
        availability.put("Double", 1);
        availability.put("Suite", 1);
    }

    public int getAvailability(String type) {
        return availability.get(type);
    }

    public void decrease(String type) {

        int count = availability.get(type);

        availability.put(type, count - 1);
    }

    public void showInventory() {

        System.out.println("\nInventory");

        for (String k : availability.keySet()) {

            System.out.println(
                    k + " = " + availability.get(k)
            );
        }
    }
}


// ---------------- Booking Service ----------------

class BookingService {

    private RoomInventory inventory;

    // Map room type -> assigned IDs
    private HashMap<String, Set<String>> allocatedRooms;

    // all used IDs
    private Set<String> usedIDs;

    private int counter = 1;

    public BookingService(RoomInventory inv) {

        inventory = inv;

        allocatedRooms = new HashMap<>();

        allocatedRooms.put("Single", new HashSet<>());
        allocatedRooms.put("Double", new HashSet<>());
        allocatedRooms.put("Suite", new HashSet<>());

        usedIDs = new HashSet<>();
    }


    public void processQueue(BookingQueue queue) {

        while (!queue.isEmpty()) {

            Reservation r = queue.nextRequest();

            String type = r.getRoomType();

            System.out.println(
                    "\nProcessing "
                            + r.getGuestName()
            );

            int available =
                    inventory.getAvailability(type);

            // check availability
            if (available > 0) {

                String id =
                        generateRoomID(type);

                // record id
                allocatedRooms
                        .get(type)
                        .add(id);

                usedIDs.add(id);

                // update inventory
                inventory.decrease(type);

                System.out.println(
                        "Confirmed "
                                + type
                                + " Room ID="
                                + id
                );

            } else {

                System.out.println(
                        "No room available for "
                                + type
                );
            }
        }
    }


    private String generateRoomID(String type) {

        String id;

        do {
            id = type + "-" + counter++;
        }
        while (usedIDs.contains(id));

        return id;
    }


    public void showAllocations() {

        System.out.println("\nAllocated Rooms");

        for (String t :
                allocatedRooms.keySet()) {

            System.out.println(
                    t + " -> "
                            + allocatedRooms.get(t)
            );
        }
    }
}


// ---------------- Main ----------------

public class HotelBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory =
                new RoomInventory();

        BookingQueue queue =
                new BookingQueue();

        queue.addRequest(
                new Reservation(
                        "Pranav",
                        "Single"
                ));

        queue.addRequest(
                new Reservation(
                        "Rahul",
                        "Single"
                ));

        queue.addRequest(
                new Reservation(
                        "Anu",
                        "Single"
                ));

        queue.addRequest(
                new Reservation(
                        "Kiran",
                        "Suite"
                ));


        BookingService service =
                new BookingService(inventory);

        service.processQueue(queue);

        inventory.showInventory();

        service.showAllocations();
    }
}