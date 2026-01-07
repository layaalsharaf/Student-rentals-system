import java.time.LocalDate;

public class Booking {
    private Student student;
    private Room room;
    private LocalDate bookingStart;
    private LocalDate bookingEnd;
    private String status; // "Pending", "Approved", "Rejected"

    public Booking(Student student, Room room, LocalDate bookingStart, LocalDate bookingEnd) {
        this.student = student;
        this.room = room;
        this.bookingStart = bookingStart;
        this.bookingEnd = bookingEnd;
        this.status = "Pending";
    }

    // Getters
    public Student getStudent() {
        return student;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDate getBookingStart() {
        return bookingStart;
    }

    public LocalDate getBookingEnd() {
        return bookingEnd;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
        if (status.equals("Approved")) {
            room.setAvailable(false);
        } else if (status.equals("Rejected") && room.isAvailable() == false) {
            // Only re-enable if it was booked due to this booking
            // Simplified: assume one booking at a time
            room.setAvailable(true);
        }
    }

    @Override
    public String toString() {
        return String.format(
            "Booking for %s by %s | Dates: %s to %s | Status: %s",
            room.getAddress(), student.getName(), bookingStart, bookingEnd, status
        );
    }
}