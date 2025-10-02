package karaoke.service;

import karaoke.model.Room;
import karaoke.util.FileUtil;

import java.util.*;
import java.util.stream.Collectors;

public class RoomService {
    private final String FILE = "rooms.txt";
    private List<Room> rooms = new ArrayList<>();

    public RoomService() { load(); }

    public void load() {
        rooms.clear();
        List<String> lines = FileUtil.readLines(FILE);
        for (String l : lines) {
            if (l.trim().isEmpty()) continue;
            rooms.add(Room.fromFileString(l));
        }
    }

    public void save() {
        List<String> lines = rooms.stream().map(Room::toFileString).collect(Collectors.toList());
        FileUtil.writeLines(FILE, lines);
    }

    public void add(Room r) { rooms.add(r); save(); }

    public boolean edit(String id, String name, String type, Integer capacity, Double pricePerHour, String status) {
        for (Room r : rooms) {
            if (r.getId().equals(id)) {
                if (name != null) r.setName(name);
                if (type != null) r.setType(type);
                if (capacity != null) r.setCapacity(capacity);
                if (pricePerHour != null) r.setPricePerHour(pricePerHour);
                if (status != null) r.setStatus(status);
                save(); return true;
            }
        }
        return false;
    }

    public boolean delete(String id) {
        boolean removed = rooms.removeIf(r -> r.getId().equals(id));
        if (removed) save();
        return removed;
    }

    public Room findById(String id) {
        return rooms.stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Room> search(String key) {
        return rooms.stream().filter(r -> r.getId().contains(key) || r.getName().toLowerCase().contains(key.toLowerCase()) || r.getType().toLowerCase().contains(key.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Room> listAll() { return rooms; }
}
