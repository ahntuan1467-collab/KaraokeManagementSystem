package karaoke.service;

import karaoke.model.Room;
import java.util.ArrayList;
import java.util.List;

public class RoomService {
    private List<Room> rooms = new ArrayList<>();

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public List<Room> getAllRooms() {
        return rooms;
    }

    public Room findById(String id) {
        return rooms.stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null);
    }
}
