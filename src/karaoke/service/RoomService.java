package karaoke.service;

import karaoke.model.Room;
import java.io.*;
import java.util.*;

public class RoomService {
    private List<Room> rooms = new ArrayList<>();

    public void addRoom(Room r) {
        rooms.add(r);
    }

    public Room findById(String id) {
        for (Room r : rooms) {
            if (r.getId().equalsIgnoreCase(id)) return r;
        }
        return null;
    }

    public boolean removeRoom(String id) {
        return rooms.removeIf(r -> r.getId().equalsIgnoreCase(id));
    }

    public List<Room> getAllRooms() {
        return rooms;
    }

    public void loadFromFile() {
        File f = new File("rooms.txt");
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 6)
                    rooms.add(new Room(p[0], p[1], p[2], Integer.parseInt(p[3]), Double.parseDouble(p[4]), p[5]));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("rooms.txt"))) {
            for (Room r : rooms) {
                pw.println(String.join(",", r.getId(), r.getName(), r.getType(),
                        String.valueOf(r.getCapacity()), String.valueOf(r.getPricePerHour()), r.getStatus()));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
