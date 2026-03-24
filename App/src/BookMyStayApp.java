/**
 * UC12 - Persistence & Recovery
 * Save and restore system state using serialization
 *
 * @author Pranav
 * @version 12.0
 */

import java.io.*;
import java.util.*;


// ---------- Reservation ----------

class Reservation implements Serializable {

    String id;
    String type;

    public Reservation(String i, String t) {
        id = i;
        type = t;
    }

    public String toString() {
        return id + " " + type;
    }
}


// ---------- Inventory ----------

class RoomInventory implements Serializable {

    HashMap<String, Integer> map;

    public RoomInventory() {

        map = new HashMap<>();

        map.put("Single", 2);
        map.put("Double", 1);
        map.put("Suite", 1);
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

class BookingHistory implements Serializable {

    List<Reservation> list;

    public BookingHistory() {

        list = new ArrayList<>();
    }

    public void add(Reservation r) {

        list.add(r);
    }

    public void show() {

        System.out.println("\nHistory");

        for (Reservation r : list) {

            System.out.println(r);
        }
    }
}


// ---------- Persistence Service ----------

class PersistenceService {

    private static final String FILE =
            "data.ser";


    // SAVE

    public static void save(
            RoomInventory inv,
            BookingHistory hist) {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(
                            new FileOutputStream(FILE)
                    );

            out.writeObject(inv);
            out.writeObject(hist);

            out.close();

            System.out.println(
                    "State saved"
            );

        } catch (Exception e) {

            System.out.println(
                    "Save failed"
            );
        }
    }


    // LOAD

    public static Object[] load() {

        try {

            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream(FILE)
                    );

            RoomInventory inv =
                    (RoomInventory) in.readObject();

            BookingHistory hist =
                    (BookingHistory) in.readObject();

            in.close();

            System.out.println(
                    "State loaded"
            );

            return new Object[]{
                    inv,
                    hist
            };

        } catch (Exception e) {

            System.out.println(
                    "No file found, starting fresh"
            );

            return null;
        }
    }
}


// ---------- Main ----------

public class HotelBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory;
        BookingHistory history;


        // try load

        Object[] data =
                PersistenceService.load();

        if (data == null) {

            inventory =
                    new RoomInventory();

            history =
                    new BookingHistory();

        } else {

            inventory =
                    (RoomInventory) data[0];

            history =
                    (BookingHistory) data[1];
        }


        // simulate booking

        Reservation r1 =
                new Reservation(
                        "R1",
                        "Single"
                );

        history.add(r1);

        inventory.map.put(
                "Single",
                inventory.map.get("Single") - 1
        );


        inventory.show();
        history.show();


        // save before exit

        PersistenceService.save(
                inventory,
                history
        );
    }
}