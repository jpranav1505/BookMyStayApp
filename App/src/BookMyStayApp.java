/**
 * UC9 - Error Handling & Validation
 * Uses validation + custom exception
 *
 * @author Pranav
 * @version 9.0
 */

import java.util.*;


// ---------------- Custom Exception ----------------

class InvalidBookingException extends Exception {

    public InvalidBookingException(String msg) {
        super(msg);
    }
}


// ---------------- Reservation ----------------

class Reservation {

    private String guest;
    private String roomType;

    public Reservation(String g, String r) {
        guest = g;
        roomType = r;
    }

    public String getGuest() {
        return guest;
    }

    public String getRoomType() {
        return roomType;
    }
}


// ---------------- Inventory ----------------

class RoomInventory {

    private HashMap<String, Integer> map;

    public RoomInventory() {

        map = new HashMap<>();

        map.put("Single", 2);
        map.put("Double", 1);
        map.put("Suite", 1);
    }

    public boolean isValidType(String type) {

        return map.containsKey(type);
    }

    public int get(String type) {

        return map.get(type);
    }

    public void decrease(String type)
            throws InvalidBookingException {

        int count = map.get(type);

        if (count <= 0) {

            throw new InvalidBookingException(
                    "No rooms available for " + type
            );
        }

        map.put(type, count - 1);
    }

    public void show() {

        System.out.println("\nInventory");

        for (String k : map.keySet()) {

            System.out.println(
                    k + " = " + map.get(k)
            );
        }
    }
}


// ---------------- Validator ----------------

class BookingValidator {

    public static void validate(
            Reservation r,
            RoomInventory inv)
            throws InvalidBookingException {

        String type = r.getRoomType();

        // check type
        if (!inv.isValidType(type)) {

            throw new InvalidBookingException(
                    "Invalid room type: " + type
            );
        }

        // check availability
        if (inv.get(type) <= 0) {

            throw new InvalidBookingException(
                    "Room not available: " + type
            );
        }
    }
}


// ---------------- Booking Service ----------------

class BookingService {

    private RoomInventory inventory;

    public BookingService(
            RoomInventory inv) {

        inventory = inv;
    }

    public void book(
            Reservation r) {

        try {

            // validate first (fail-fast)
            BookingValidator.validate(
                    r,
                    inventory
            );

            // update inventory
            inventory.decrease(
                    r.getRoomType()
            );

            System.out.println(
                    "Booking confirmed for "
                            + r.getGuest()
                            + " -> "
                            + r.getRoomType()
            );

        } catch (InvalidBookingException e) {

            System.out.println(
                    "Booking failed: "
                            + e.getMessage()
            );
        }
    }
}


// ---------------- Main ----------------

public class HotelBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory =
                new RoomInventory();

        BookingService service =
                new BookingService(
                        inventory
                );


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
                        "Suite"
                );

        Reservation r4 =
                new Reservation(
                        "Kiran",
                        "Luxury" // invalid
                );


        service.book(r1);
        service.book(r2);
        service.book(r3);
        service.book(r4);

        inventory.show();
    }
}