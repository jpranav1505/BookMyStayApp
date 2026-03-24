/**
 * UC11 - Concurrent Booking Simulation
 * Multi-threaded booking with synchronization
 *
 * @author Pranav
 * @version 11.0
 */

import java.util.*;


// ---------- Booking Request ----------

class BookingRequest {

    String guest;
    String type;

    public BookingRequest(String g, String t) {
        guest = g;
        type = t;
    }
}


// ---------- Inventory (Shared Resource) ----------

class RoomInventory {

    private HashMap<String, Integer> map;

    public RoomInventory() {

        map = new HashMap<>();

        map.put("Single", 1);
        map.put("Double", 1);
        map.put("Suite", 1);
    }


    // critical section
    public synchronized boolean allocate(String type) {

        int count = map.get(type);

        if (count <= 0) {
            return false;
        }

        map.put(type, count - 1);

        return true;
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


// ---------- Shared Queue ----------

class BookingQueue {

    private Queue<BookingRequest> queue;

    public BookingQueue() {
        queue = new LinkedList<>();
    }


    public synchronized void add(
            BookingRequest r) {

        queue.add(r);
    }


    public synchronized BookingRequest get() {

        return queue.poll();
    }
}


// ---------- Thread Processor ----------

class BookingProcessor extends Thread {

    private BookingQueue queue;

    private RoomInventory inventory;

    public BookingProcessor(
            BookingQueue q,
            RoomInventory i) {

        queue = q;
        inventory = i;
    }


    public void run() {

        while (true) {

            BookingRequest r =
                    queue.get();

            if (r == null)
                break;

            boolean ok =
                    inventory.allocate(
                            r.type
                    );

            if (ok) {

                System.out.println(
                        r.guest
                                + " booked "
                                + r.type
                );

            } else {

                System.out.println(
                        r.guest
                                + " failed "
                                + r.type
                );
            }
        }
    }
}


// ---------- Main ----------

public class HotelBookingApp {

    public static void main(String[] args)
            throws Exception {

        RoomInventory inventory =
                new RoomInventory();

        BookingQueue queue =
                new BookingQueue();


        // multiple guests

        queue.add(
                new BookingRequest(
                        "A",
                        "Single"
                ));

        queue.add(
                new BookingRequest(
                        "B",
                        "Single"
                ));

        queue.add(
                new BookingRequest(
                        "C",
                        "Suite"
                ));

        queue.add(
                new BookingRequest(
                        "D",
                        "Suite"
                ));


        // multiple threads

        BookingProcessor t1 =
                new BookingProcessor(
                        queue,
                        inventory
                );

        BookingProcessor t2 =
                new BookingProcessor(
                        queue,
                        inventory
                );


        t1.start();
        t2.start();

        t1.join();
        t2.join();


        inventory.show();
    }
}