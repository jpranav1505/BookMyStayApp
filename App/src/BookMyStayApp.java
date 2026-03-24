/**
 * UC8 - Booking History & Reporting
 * Stores confirmed bookings and generates reports
 *
 * @author Pranav
 * @version 8.0
 */

import java.util.*;


// ---------------- Reservation ----------------

class Reservation {

    private String id;
    private String guest;
    private String roomType;

    public Reservation(String i, String g, String r) {
        id = i;
        guest = g;
        roomType = r;
    }

    public String getId() {
        return id;
    }

    public String getGuest() {
        return guest;
    }

    public String getRoomType() {
        return roomType;
    }

    public void display() {

        System.out.println(
                id + " | "
                        + guest + " | "
                        + roomType
        );
    }
}


// ---------------- Booking History ----------------

class BookingHistory {

    private List<Reservation> history;

    public BookingHistory() {

        history = new ArrayList<>();
    }

    public void add(Reservation r) {

        history.add(r);

        System.out.println(
                "Stored in history: "
                        + r.getId()
        );
    }

    public List<Reservation> getAll() {

        return history;
    }
}


// ---------------- Report Service ----------------

class BookingReportService {

    private BookingHistory history;

    public BookingReportService(
            BookingHistory h) {

        history = h;
    }

    public void showAllBookings() {

        System.out.println(
                "\nBooking History"
        );

        for (Reservation r :
                history.getAll()) {

            r.display();
        }
    }


    public void summaryReport() {

        int total = 0;

        HashMap<String, Integer> count =
                new HashMap<>();

        for (Reservation r :
                history.getAll()) {

            total++;

            String type =
                    r.getRoomType();

            count.put(
                    type,
                    count.getOrDefault(
                            type, 0) + 1
            );
        }

        System.out.println(
                "\nSummary Report"
        );

        System.out.println(
                "Total Bookings = "
                        + total
        );

        for (String k :
                count.keySet()) {

            System.out.println(
                    k + " = "
                            + count.get(k)
            );
        }
    }
}


// ---------------- Main ----------------

public class HotelBookingApp {

    public static void main(String[] args) {

        BookingHistory history =
                new BookingHistory();

        // confirmed bookings

        Reservation r1 =
                new Reservation(
                        "Single-1",
                        "Pranav",
                        "Single"
                );

        Reservation r2 =
                new Reservation(
                        "Suite-2",
                        "Rahul",
                        "Suite"
                );

        Reservation r3 =
                new Reservation(
                        "Double-3",
                        "Anu",
                        "Double"
                );


        // store in history

        history.add(r1);
        history.add(r2);
        history.add(r3);


        // reporting

        BookingReportService report =
                new BookingReportService(
                        history
                );

        report.showAllBookings();

        report.summaryReport();
    }
}