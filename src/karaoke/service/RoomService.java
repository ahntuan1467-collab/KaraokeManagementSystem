package karaoke.service;

import karaoke.model.Room;
import java.util.ArrayList;
import java.util.List;

public class RoomService {
    private List<Room> rooms = new ArrayList<>();

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void displayAllRooms() {
        System.out.println("\n--- DANH SÁCH PHÒNG ---");
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    // Thêm findById để Main.java gọi được
    public Room findById(String id) {
        for (Room r : rooms) {
            if (r.getId().equalsIgnoreCase(id)) {
                return r;
            }
        }
        return null;
    }
}
