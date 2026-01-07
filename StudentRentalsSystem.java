import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentRentalsSystem {
    private List<User> users = new ArrayList<>();
    private List<Room> allRooms = new ArrayList<>();
    private List<Booking> allBookings = new ArrayList<>();
    private User currentUser = null;
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        StudentRentalsSystem system = new StudentRentalsSystem();
        system.run();
    }

    public void run() {
        System.out.println("=== Welcome to StudentRentals ===\n");
        while (true) {
            if (currentUser == null) {
                showMainMenu();
            } else if (currentUser instanceof Homeowner) {
                showHomeownerMenu();
            } else if (currentUser instanceof Student) {
                showStudentMenu();
            }
        }
    }

    private void showMainMenu() {
        System.out.println("\n1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");
        int choice = readInt();

        switch (choice) {
            case 1 -> registerUser();
            case 2 -> loginUser();
            case 3 -> {
                System.out.println("Thank you for using StudentRentals!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice. Try again.");
        }
    }

    private void registerUser() {
        System.out.println("\n--- Registration ---");
        System.out.println("1. Register as Homeowner");
        System.out.println("2. Register as Student");
        System.out.print("Choose role: ");
        int role = readInt();

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();

        String email;
        while (true) {
            System.out.print("Enter email: ");
            email = scanner.nextLine().trim();
            boolean emailExists = false;
            for (User u : users) {
                if (u.getEmail().equalsIgnoreCase(email)) {
                    emailExists = true;
                    break;
                }
            }
            if (emailExists) {
                System.out.println("Email already exists. Try another.");
            } else if (email.isEmpty()) {
                System.out.println("Email cannot be empty.");
            } else {
                break;
            }
        }

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Enter phone: ");
        String phone = scanner.nextLine().trim();

        User newUser = (role == 1)
                ? new Homeowner(name, email, password, phone)
                : new Student(name, email, password, phone);

        users.add(newUser);
        System.out.println("Registration successful! You can now log in.");
    }

    private void loginUser() {
        System.out.println("\n--- Login ---");
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        currentUser = null;
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email) && user.getPassword().equals(password)) {
                currentUser = user;
                break;
            }
        }

        if (currentUser != null) {
            System.out.println("Login successful! Welcome, " + currentUser.getName() + "!");
        } else {
            System.out.println("Invalid email or password. Please try again.");
        }
    }

    private void showHomeownerMenu() {
        System.out.println("\n--- Homeowner Menu ---");
        System.out.println("1. Add Room");
        System.out.println("2. View My Rooms");
        System.out.println("3. Edit Room");
        System.out.println("4. Remove Room");
        System.out.println("5. View Booking Requests");
        System.out.println("6. Logout");
        System.out.print("Choose an option: ");
        int choice = readInt();

        switch (choice) {
            case 1 -> addRoom();
            case 2 -> viewMyRooms();
            case 3 -> editRoom();
            case 4 -> removeRoom();
            case 5 -> viewBookingRequests();
            case 6 -> {
                currentUser = null;
                System.out.println("Logged out successfully.");
            }
            default -> System.out.println("Invalid choice.");
        }
    }

    private void addRoom() {
        System.out.println("\n--- Add New Room ---");
        System.out.print("Enter address: ");
        String address = scanner.nextLine().trim();

        System.out.print("Enter monthly rent: ");
        double rent = readDouble();
        if (rent <= 0) {
            System.out.println("Rent must be positive.");
            return;
        }

        LocalDate start = readDate("Enter availability start date (YYYY-MM-DD): ");
        LocalDate end = readDate("Enter availability end date (YYYY-MM-DD): ");

        if (start.isAfter(end)) {
            System.out.println("Start date cannot be after end date.");
            return;
        }

        System.out.print("Enter description: ");
        String desc = scanner.nextLine().trim();

        Room room = new Room(address, rent, start, end, desc, (Homeowner) currentUser);
        ((Homeowner) currentUser).addRoom(room);
        allRooms.add(room);
        System.out.println("Room added successfully!");
    }

    private void viewMyRooms() {
        List<Room> rooms = ((Homeowner) currentUser).getOwnedRooms();
        if (rooms.isEmpty()) {
            System.out.println("You have no rooms listed yet.");
            return;
        }
        System.out.println("\n--- Your Rooms ---");
        for (int i = 0; i < rooms.size(); i++) {
            System.out.println((i + 1) + ".\n" + rooms.get(i) + "\n");
        }
    }

    private void editRoom() {
        List<Room> rooms = ((Homeowner) currentUser).getOwnedRooms();
        if (rooms.isEmpty()) {
            System.out.println("No rooms to edit.");
            return;
        }
        viewMyRooms();
        System.out.print("Enter room number to edit (or 0 to cancel): ");
        int index = readInt() - 1;
        if (index < 0 || index >= rooms.size()) {
            System.out.println("Operation cancelled or invalid number.");
            return;
        }
        Room room = rooms.get(index);

        System.out.print("New address (leave empty to keep current): ");
        String addr = scanner.nextLine().trim();
        if (!addr.isEmpty()) room.setAddress(addr);

        System.out.print("New monthly rent (enter 0 to keep current): ");
        double rent = readDouble();
        if (rent > 0) room.setMonthlyRent(rent);

        System.out.print("New start date (YYYY-MM-DD, leave empty to keep): ");
        String startStr = scanner.nextLine().trim();
        if (!startStr.isEmpty()) {
            try {
                room.setStartAvailability(LocalDate.parse(startStr));
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date ignored.");
            }
        }

        System.out.print("New end date (YYYY-MM-DD, leave empty to keep): ");
        String endStr = scanner.nextLine().trim();
        if (!endStr.isEmpty()) {
            try {
                room.setEndAvailability(LocalDate.parse(endStr));
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date ignored.");
            }
        }

        System.out.print("New description (leave empty to keep current): ");
        String desc = scanner.nextLine().trim();
        if (!desc.isEmpty()) room.setDescription(desc);

        System.out.println("Room updated successfully!");
    }

    private void removeRoom() {
        List<Room> rooms = ((Homeowner) currentUser).getOwnedRooms();
        if (rooms.isEmpty()) {
            System.out.println("No rooms to remove.");
            return;
        }
        viewMyRooms();
        System.out.print("Enter room number to remove (or 0 to cancel): ");
        int index = readInt() - 1;
        if (index < 0 || index >= rooms.size()) {
            System.out.println("Operation cancelled.");
            return;
        }
        Room room = rooms.get(index);
        ((Homeowner) currentUser).removeRoom(room);
        allRooms.remove(room);
        // Also remove any related bookings
        allBookings.removeIf(b -> b.getRoom().equals(room));
        System.out.println("Room removed successfully.");
    }

    private void viewBookingRequests() {
        List<Booking> requests = new ArrayList<>();
        for (Booking b : allBookings) {
            if (b.getRoom().getOwner().equals(currentUser) && b.getStatus().equals("Pending")) {
                requests.add(b);
            }
        }

        if (requests.isEmpty()) {
            System.out.println("No pending booking requests.");
            return;
        }

        System.out.println("\n--- Pending Booking Requests ---");
        for (int i = 0; i < requests.size(); i++) {
            System.out.println((i + 1) + ". " + requests.get(i));
        }

        System.out.print("Enter request number to approve/reject (0 to cancel): ");
        int index = readInt() - 1;
        if (index < 0 || index >= requests.size()) {
            System.out.println("Operation cancelled.");
            return;
        }

        System.out.print("1. Approve  2. Reject: ");
        int action = readInt();
        String status = (action == 1) ? "Approved" : "Rejected";
        requests.get(index).setStatus(status);
        System.out.println("Booking request " + status.toLowerCase() + ".");
    }

    private void showStudentMenu() {
        System.out.println("\n--- Student Menu ---");
        System.out.println("1. View Available Rooms");
        System.out.println("2. Submit Booking Request");
        System.out.println("3. View My Bookings");
        System.out.println("4. Logout");
        System.out.print("Choose an option: ");
        int choice = readInt();

        switch (choice) {
            case 1 -> viewAvailableRooms();
            case 2 -> submitBookingRequest();
            case 3 -> viewMyBookings();
            case 4 -> {
                currentUser = null;
                System.out.println("Logged out successfully.");
            }
            default -> System.out.println("Invalid choice.");
        }
    }

    private void viewAvailableRooms() {
        List<Room> available = new ArrayList<>();
        for (Room r : allRooms) {
            if (r.isAvailable()) {
                available.add(r);
            }
        }

        if (available.isEmpty()) {
            System.out.println("No rooms currently available.");
            return;
        }

        System.out.println("\n--- Available Rooms ---");
        for (int i = 0; i < available.size(); i++) {
            System.out.println((i + 1) + ".\n" + available.get(i) + "\n");
        }
    }

    private void submitBookingRequest() {
        viewAvailableRooms();
        List<Room> available = new ArrayList<>();
        for (Room r : allRooms) {
            if (r.isAvailable()) available.add(r);
        }
        if (available.isEmpty()) return;

        System.out.print("Enter room number to book (or 0 to cancel): ");
        int index = readInt() - 1;
        if (index < 0 || index >= available.size()) {
            System.out.println("Operation cancelled.");
            return;
        }
        Room selected = available.get(index);

        LocalDate start = readDate("Enter desired start date (YYYY-MM-DD): ");
        LocalDate end = readDate("Enter desired end date (YYYY-MM-DD): ");

        if (start.isBefore(selected.getStartAvailability()) ||
            end.isAfter(selected.getEndAvailability()) ||
            start.isAfter(end)) {
            System.out.println("Requested dates are not within the room's availability period.");
            return;
        }

        Booking booking = new Booking((Student) currentUser, selected, start, end);
        ((Student) currentUser).addBooking(booking);
        allBookings.add(booking);
        System.out.println("Booking request submitted successfully! Awaiting homeowner approval.");
    }

    private void viewMyBookings() {
        List<Booking> bookings = ((Student) currentUser).getBookings();
        if (bookings.isEmpty()) {
            System.out.println("You have no bookings yet.");
            return;
        }
        System.out.println("\n--- Your Bookings ---");
        for (int i = 0; i < bookings.size(); i++) {
            System.out.println((i + 1) + ". " + bookings.get(i));
        }
    }

    // Helper methods for safe input
    private int readInt() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private double readDouble() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
    }
}