import java.util.ArrayList;
import java.util.List;

public class Homeowner extends User {
    private List<Room> ownedRooms;

    public Homeowner(String name, String email, String password, String phone) {
        super(name, email, password, phone);
        this.ownedRooms = new ArrayList<>();
    }

    public List<Room> getOwnedRooms() {
        return ownedRooms;
    }

    public void addRoom(Room room) {
        ownedRooms.add(room);
    }

    public void removeRoom(Room room) {
        ownedRooms.remove(room);
    }
}