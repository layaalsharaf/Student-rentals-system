import java.time.LocalDate;

public class Room {
    private String address;
    private double monthlyRent;
    private LocalDate startAvailability;
    private LocalDate endAvailability;
    private String description;
    private boolean isAvailable;
    private Homeowner owner;

    public Room(String address, double monthlyRent, LocalDate startAvailability,
                LocalDate endAvailability, String description, Homeowner owner) {
        this.address = address;
        this.monthlyRent = monthlyRent;
        this.startAvailability = startAvailability;
        this.endAvailability = endAvailability;
        this.description = description;
        this.isAvailable = true;
        this.owner = owner;
    }

    // Getters
    public String getAddress() {
        return address;
    }

    public double getMonthlyRent() {
        return monthlyRent;
    }

    public LocalDate getStartAvailability() {
        return startAvailability;
    }

    public LocalDate getEndAvailability() {
        return endAvailability;
    }

    public String getDescription() {
        return description;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public Homeowner getOwner() {
        return owner;
    }

    // Setters
    public void setAddress(String address) {
        this.address = address;
    }

    public void setMonthlyRent(double monthlyRent) {
        this.monthlyRent = monthlyRent;
    }

    public void setStartAvailability(LocalDate startAvailability) {
        this.startAvailability = startAvailability;
    }

    public void setEndAvailability(LocalDate endAvailability) {
        this.endAvailability = endAvailability;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return String.format(
            "Address: %s | Rent: $%.2f/month | Available: %s to %s | Status: %s\nDescription: %s\nOwner: %s",
            address, monthlyRent, startAvailability, endAvailability,
            isAvailable ? "Available" : "Booked",
            description, owner.getName()
        );
    }
}