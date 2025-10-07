package javaassignment;
public class Movie {
    private String title;
    private int duration; // in minutes
    private String genre;

    public Movie(String title, int duration, String genre) {
        this.title = title;
        this.duration = duration;
        this.genre = genre;
    }

    public String getDetails() {
        return title + " (" + genre + ", " + duration + " mins)";
    }

    public String getTitle() {
        return title;
    }
}
