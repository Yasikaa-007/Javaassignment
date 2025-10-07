package javaassignment;
import java.util.*;

public class Booking {
    private static int bookingCounter = 1000;
    private int bookingId;
    private Customer customer;
    private Show show;
    private List<Seat> seats;
    private boolean isPaid;

    public Booking(Customer customer, Show show, List<Seat> seats) {
        this.bookingId = bookingCounter++;
        this.customer = customer;
        this.show = show;
        this.seats = seats;
        this.isPaid = false;

        for (Seat seat : seats) {
            show.bookSeat(seat);
        }
    }

    public void confirmPayment() {
        isPaid = true;
    }

    public void cancelBooking() {
        for (Seat seat : seats) {
            show.cancelSeat(seat);
        }
        System.out.println("Booking cancelled.");
    }

    public String getReceipt() {
        int pricePerSeat = 100;
        double tax = 0.18;
        int subtotal = seats.size() * pricePerSeat;
        double total = subtotal + (subtotal * tax);
        return "Booking ID: " + bookingId + "\nCustomer: " + customer.getName() +
                "\nSeats: " + seats.size() + "\nSubtotal: " + subtotal +
                "\nTax: " + (subtotal * tax) + "\nTotal: " + total;
    }

    public int getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }
}

