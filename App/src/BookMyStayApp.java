/**
 * UC10 - Booking Cancellation & Inventory Rollback
 * Uses Stack for rollback
 *
 * @author Pranav
 * @version 10.0
 */

import java.util.*;


// ---------- Reservation ----------

class Reservation {

    private String id;
    private String type;

    public Reservation(String i, String t) {
        id = i;
        type = t;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }
}


// ---------- Inventory ----------

class RoomInventory {

    private HashMap<String, Integer> map;

    public RoomInventory() {

        map = new HashMap<>();

        map.put("Single", 1);
        map.put("Double", 1);
        map.put("Suite", 1);
    }

    public void decrease(String type) {
        map.put(type, map.get(type) - 1);
    }

    public void increase(String type) {
        map.put(type, map.get(type) + 1);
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


// ---------- Booking History ----------

class BookingHistory {

    private HashMap<String, Reservation> history;

    public BookingHistory() {
        history = new HashMap<>();
    }

    public void add(Reservation r) {
        history.put(r.getId(), r);
    }

    public boolean exists(String id) {
        return history.containsKey(id);
    }

    public Reservation get(String id) {
        return history.get(id);
    }

    public void remove(String id) {
        history.remove(id);
    }
}


// ---------- Cancellation Service ----------

class CancellationService {

    private RoomInventory inventory;

    private BookingHistory history;

    private Stack<String> rollbackStack;

    public CancellationService(
            RoomInventory inv,
            BookingHistory hist) {

        inventory = inv;
        history = hist;

        rollbackStack = new Stack<>();
    }


    public void cancel(String id) {

        // validate
        if (!history.exists(id)) {

            System.out.println(
                    "Cancel failed: not found "
                            + id
            );
            return;
        }

        Reservation r =
                history.get(id);

        String type =
                r.getType();

        // push to stack
        rollbackStack.push(id);

        // restore inventory
        inventory.increase(type);

        // remove from history
        history.remove(id);

        System.out.println(
                "Cancelled "
                        + id
        );
    }


    public void showRollback() {

        System.out.println(
                "\nRollback Stack"
        );

        for (String s : rollbackStack) {

            System.out.println(s);
        }
    }
}


// ---------- Main ----------

public class HotelBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory =
                new RoomInventory();

        BookingHistory history =
                new BookingHistory();


        Reservation r1 =
                new Reservation(
                        "Single-1",
                        "Single"
                );

        Reservation r2 =
                new Reservation(
                        "Suite-2",
                        "Suite"
                );


        // simulate confirmed bookings

        history.add(r1);
        history.add(r2);

        inventory.decrease("Single");
        inventory.decrease("Suite");


        CancellationService cancel =
                new CancellationService(
                        inventory,
                        history
                );


        cancel.cancel("Single-1");

        cancel.cancel("Single-1"); // invalid

        cancel.cancel("Suite-2");


        inventory.show();

        cancel.showRollback();
    }
}