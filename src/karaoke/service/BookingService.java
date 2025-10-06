package karaoke.service;

import karaoke.model.Booking;
import java.util.ArrayList;
import java.util.List;

public class BookingService {
    private List<Booking> bookings = new ArrayList<>();

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public void displayAllBookings() {
        System.out.println("\n--- DANH SÁCH ĐẶT PHÒNG ---");
        for (Booking b : bookings) {
            System.out.println(b);
        }
    }

    public Booking findById(String id) {
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(id)) {
                return b;
            }
        }
        return null;
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }
}
