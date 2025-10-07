package javaassignment;
import java.util.*;

public class Show {
    private static int idCounter = 100;
    private int showId;
    private Movie movie;
    private Screen screen;
    private String time;

    public Show(Movie movie, Screen screen, String time) {
        this.showId = idCounter++;
        this.movie = movie;
        this.screen = screen;
        this.time = time;
    }

    public List<Seat> getAvailableSeats() {
        return screen.getAvailableSeats();
    }

    public void bookSeat(Seat seat) {
        if (!seat.isBooked()) {
            seat.book();
        }
    }

    public void cancelSeat(Seat seat) {
        if (seat.isBooked()) {
            seat.cancel();
        }
    }

    public String getInfo() {
        return "Show ID: " + showId + " | Movie: " + movie.getTitle() + " | Time: " + time + " | Screen: " + screen.getScreenId();
    }

    public int getShowId() {
        return showId;
    }

    public Movie getMovie() {
        return movie;
    }

    public Screen getScreen() {
        return screen;
    }
}
