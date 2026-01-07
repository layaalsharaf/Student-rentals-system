import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private List<Booking> bookings;

    public Student(String name, String email, String password, String phone) {
        super(name, email, password, phone);
        this.bookings = new ArrayList<>();
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }
}