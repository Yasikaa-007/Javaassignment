package javaassignment;
import java.util.*;

public class CinemaApp {
    private static Scanner scanner = new Scanner(System.in);
    private static List<Movie> movies = new ArrayList<>();
    private static List<Screen> screens = new ArrayList<>();
    private static List<Show> shows = new ArrayList<>();
    private static List<Customer> customers = new ArrayList<>();
    private static List<Booking> bookings = new ArrayList<>();
    private static List<ConcessionOrder> orders = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Cinema Ticketing System ---");
            System.out.println("1. Add Movie");
            System.out.println("2. Add Screen");
            System.out.println("3. Schedule Show");
            System.out.println("4. Add Customer");
            System.out.println("5. Book Seats");
            System.out.println("6. Cancel Booking");
            System.out.println("7. Order Concessions");
            System.out.println("8. Display Shows & Availability");
            System.out.println("9. Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addMovie();
                case 2 -> addScreen();
                case 3 -> scheduleShow();
                case 4 -> addCustomer();
                case 5 -> bookSeats();
                case 6 -> cancelBooking();
                case 7 -> orderConcessions();
                case 8 -> displayShows();
                case 9 -> {
                    System.out.println("Exiting system. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addMovie() {
        System.out.print("Enter movie title: ");
        String title = scanner.nextLine();
        System.out.print("Enter duration (in minutes): ");
        int duration = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter genre: ");
        String genre = scanner.nextLine();

        movies.add(new Movie(title, duration, genre));
        System.out.println("Movie added successfully.");
    }

    private static void addScreen() {
        System.out.print("Enter screen ID: ");
        int id = scanner.nextInt();
        System.out.print("Enter capacity: ");
        int cap = scanner.nextInt();
        scanner.nextLine();

        screens.add(new Screen(id, cap));
        System.out.println("Screen added successfully.");
    }

    private static void scheduleShow() {
        if (movies.isEmpty() || screens.isEmpty()) {
            System.out.println("Please add movies and screens first.");
            return;
        }

        System.out.println("Select Movie:");
        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + ". " + movies.get(i).getDetails());
        }
        int movieChoice = scanner.nextInt() - 1;

        System.out.println("Select Screen:");
        for (int i = 0; i < screens.size(); i++) {
            System.out.println((i + 1) + ". Screen " + screens.get(i).getScreenId());
        }
        int screenChoice = scanner.nextInt() - 1;

        scanner.nextLine(); // consume newline
        System.out.print("Enter show time (e.g., 18:30): ");
        String time = scanner.nextLine();

        Show show = new Show(movies.get(movieChoice), screens.get(screenChoice), time);
        shows.add(show);
        System.out.println("Show scheduled successfully.");
    }

    private static void addCustomer() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();
        Customer customer = new Customer(name);
        customers.add(customer);
        System.out.println("Customer added. ID: " + customer.getCustomerId());
    }

    private static void bookSeats() {
        if (customers.isEmpty() || shows.isEmpty()) {
            System.out.println("Please add customers and schedule shows first.");
            return;
        }

        System.out.println("Select Customer:");
        for (int i = 0; i < customers.size(); i++) {
            System.out.println((i + 1) + ". " + customers.get(i).getName());
        }
        int custChoice = scanner.nextInt() - 1;

        System.out.println("Select Show:");
        for (int i = 0; i < shows.size(); i++) {
            System.out.println((i + 1) + ". " + shows.get(i).getInfo());
        }
        int showChoice = scanner.nextInt() - 1;

        Show selectedShow = shows.get(showChoice);
        List<Seat> available = selectedShow.getAvailableSeats();
        if (available.isEmpty()) {
            System.out.println("No seats available for this show.");
            return;
        }

        System.out.println("Available Seats:");
        for (Seat seat : available) {
            System.out.print(seat.getSeatNumber() + " ");
        }
        System.out.println();

        System.out.print("Enter number of seats to book: ");
        int numSeats = scanner.nextInt();
        scanner.nextLine();
        List<Seat> selectedSeats = new ArrayList<>();

        for (int i = 0; i < numSeats; i++) {
            System.out.print("Enter seat number " + (i + 1) + ": ");
            String seatNum = scanner.nextLine();
            Optional<Seat> seatOpt = available.stream()
                    .filter(s -> s.getSeatNumber().equalsIgnoreCase(seatNum))
                    .findFirst();

            if (seatOpt.isPresent()) {
                selectedSeats.add(seatOpt.get());
            } else {
                System.out.println("Invalid seat number or already booked.");
                i--; // retry
            }
        }

        Booking booking = new Booking(customers.get(custChoice), selectedShow, selectedSeats);
        booking.confirmPayment(); // For simplicity, auto-confirm payment
        bookings.add(booking);

        System.out.println("Booking Confirmed!");
        System.out.println(booking.getReceipt());
    }

    private static void cancelBooking() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        System.out.println("Select Booking to Cancel:");
        for (int i = 0; i < bookings.size(); i++) {
            System.out.println((i + 1) + ". Booking ID: " + bookings.get(i).getBookingId() +
                    " | Customer: " + bookings.get(i).getCustomer().getName());
        }

        int cancelChoice = scanner.nextInt() - 1;
        if (cancelChoice >= 0 && cancelChoice < bookings.size()) {
            bookings.get(cancelChoice).cancelBooking();
            bookings.remove(cancelChoice);
        } else {
            System.out.println("Invalid booking selection.");
        }
    }

    private static void orderConcessions() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        System.out.println("Select Customer:");
        for (int i = 0; i < customers.size(); i++) {
            System.out.println((i + 1) + ". " + customers.get(i).getName());
        }
        int custChoice = scanner.nextInt() - 1;

        scanner.nextLine(); // consume newline

        System.out.print("Link to a booking? (yes/no): ");
        String link = scanner.nextLine();

        Booking linkedBooking = null;
        if (link.equalsIgnoreCase("yes") && !bookings.isEmpty()) {
            System.out.println("Select Booking:");
            for (int i = 0; i < bookings.size(); i++) {
                System.out.println((i + 1) + ". Booking ID: " + bookings.get(i).getBookingId());
            }
            int bChoice = scanner.nextInt() - 1;
            linkedBooking = bookings.get(bChoice);
            scanner.nextLine();
        }

        ConcessionOrder order = new ConcessionOrder(customers.get(custChoice), linkedBooking);

        while (true) {
            System.out.print("Enter item name (popcorn/soda/nachos) or 'done': ");
            String item = scanner.nextLine();
            if (item.equalsIgnoreCase("done")) break;

            System.out.print("Enter quantity: ");
            int qty = scanner.nextInt();
            scanner.nextLine();

            order.addItem(item, qty);
        }

        orders.add(order);
        System.out.println("Concession Order Placed!");
        System.out.println(order.getReceipt());
    }

    private static void displayShows() {
        if (shows.isEmpty()) {
            System.out.println("No shows scheduled.");
            return;
        }

        for (Show show : shows) {
            System.out.println(show.getInfo());
            List<Seat> available = show.getAvailableSeats();
            System.out.print("Available Seats: ");
            for (Seat seat : available) {
                System.out.print(seat.getSeatNumber() + " ");
            }
            System.out.println("\n---------------------------");
        }
    }
}