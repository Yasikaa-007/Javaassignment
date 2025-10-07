package javaassignment;
import java.util.*;

public class Screen {
    private int screenId;
    private int capacity;
    private List<Seat> seats;

    public Screen(int screenId, int capacity) {
        this.screenId = screenId;
        this.capacity = capacity;
        seats = new ArrayList<>();
        for (int i = 1; i <= capacity; i++) {
            seats.add(new Seat("S" + i));
        }
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public List<Seat> getAvailableSeats() {
        List<Seat> available = new ArrayList<>();
        for (Seat seat : seats) {
            if (!seat.isBooked()) {
                available.add(seat);
            }
        }
        return available;
    }

    public int getScreenId() {
        return screenId;
    }
}
