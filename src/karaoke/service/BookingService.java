package karaoke.service;

import karaoke.model.Booking;
import karaoke.util.FileUtil;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class BookingService {
    private final String FILE = "bookings.txt";
    private List<Booking> bookings = new ArrayList<>();

    public BookingService() { load(); }

    public void load() {
        bookings.clear();
        List<String> lines = FileUtil.readLines(FILE);
        for (String l : lines) {
            if (l.trim().isEmpty()) continue;
            bookings.add(Booking.fromFileString(l));
        }
    }

    public void save() {
        List<String> lines = bookings.stream().map(Booking::toFileString).collect(Collectors.toList());
        FileUtil.writeLines(FILE, lines);
    }

    public boolean isAvailable(String roomId, LocalDateTime start, LocalDateTime end) {
        for (Booking b : bookings) {
            if (!b.getRoomId().equals(roomId)) continue;
            // overlap check: start < b.end && b.start < end
            if (start.isBefore(b.getEnd()) && b.getStart().isBefore(end)) {
                return false;
            }
        }
        return true;
    }

    public boolean add(Booking b) {
        if (!isAvailable(b.getRoomId(), b.getStart(), b.getEnd())) return false;
        bookings.add(b);
        save(); return true;
    }

    public boolean edit(String id, String roomId, String customerId, LocalDateTime start, LocalDateTime end) {
        for (int i=0;i<bookings.size();i++) {
            Booking b = bookings.get(i);
            if (b.getId().equals(id)) {
                // check availability if room/time changed
                String rid = roomId == null ? b.getRoomId() : roomId;
                LocalDateTime s = start == null ? b.getStart() : start;
                LocalDateTime e = end == null ? b.getEnd() : end;
                // remove current booking temporarily
                bookings.remove(i);
                boolean ok = isAvailable(rid, s, e);
                if (!ok) { bookings.add(i, b); return false; }
                Booking nb = new Booking(id, customerId == null ? b.getCustomerId() : customerId, rid, s, e);
                bookings.add(i, nb); save(); return true;
            }
        }
        return false;
    }

    public boolean delete(String id) {
        boolean removed = bookings.removeIf(b -> b.getId().equals(id));
        if (removed) save();
        return removed;
    }

    public Booking findById(String id) {
        return bookings.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Booking> listAll() { return bookings; }

    public List<Booking> search(String key) {
        return bookings.stream().filter(b -> b.getId().contains(key) || b.getCustomerId().contains(key) || b.getRoomId().contains(key)).collect(Collectors.toList());
    }
}
