/**
 * UC7 - Add-On Service Selection
 * Optional services added without changing booking logic
 *
 * @author Pranav
 * @version 7.0
 */

import java.util.*;


// ---------------- Reservation ----------------

class Reservation {

    private String reservationId;
    private String guestName;

    public Reservation(String id, String name) {
        reservationId = id;
        guestName = name;
    }

    public String getId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }
}


// ---------------- Service ----------------

class AddOnService {

    private String name;
    private int cost;

    public AddOnService(String n, int c) {
        name = n;
        cost = c;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }
}


// ---------------- Service Manager ----------------

class AddOnServiceManager {

    // reservationID -> list of services
    private HashMap<String,
            List<AddOnService>> serviceMap;

    public AddOnServiceManager() {

        serviceMap = new HashMap<>();
    }


    public void addService(
            String reservationId,
            AddOnService service) {

        serviceMap.putIfAbsent(
                reservationId,
                new ArrayList<>()
        );

        serviceMap
                .get(reservationId)
                .add(service);

        System.out.println(
                "Added service "
                        + service.getName()
                        + " to "
                        + reservationId
        );
    }


    public int getTotalCost(
            String reservationId) {

        int total = 0;

        List<AddOnService> list =
                serviceMap.get(reservationId);

        if (list != null) {

            for (AddOnService s : list) {
                total += s.getCost();
            }
        }

        return total;
    }


    public void showServices(
            String reservationId) {

        System.out.println(
                "\nServices for "
                        + reservationId
        );

        List<AddOnService> list =
                serviceMap.get(reservationId);

        if (list == null) {
            System.out.println("None");
            return;
        }

        for (AddOnService s : list) {

            System.out.println(
                    s.getName()
                            + " Cost="
                            + s.getCost()
            );
        }

        System.out.println(
                "Total Add-On Cost="
                        + getTotalCost(
                        reservationId)
        );
    }
}


// ---------------- Main ----------------

public class HotelBookingApp {

    public static void main(String[] args) {

        // existing reservation IDs
        Reservation r1 =
                new Reservation(
                        "Single-1",
                        "Pranav"
                );

        Reservation r2 =
                new Reservation(
                        "Suite-2",
                        "Rahul"
                );


        AddOnServiceManager manager =
                new AddOnServiceManager();


        // services
        AddOnService wifi =
                new AddOnService(
                        "WiFi",
                        200
                );

        AddOnService breakfast =
                new AddOnService(
                        "Breakfast",
                        300
                );

        AddOnService parking =
                new AddOnService(
                        "Parking",
                        150
                );


        // add services
        manager.addService(
                r1.getId(),
                wifi
        );

        manager.addService(
                r1.getId(),
                breakfast
        );

        manager.addService(
                r2.getId(),
                parking
        );


        // show
        manager.showServices(
                r1.getId()
        );

        manager.showServices(
                r2.getId()
        );
    }
}