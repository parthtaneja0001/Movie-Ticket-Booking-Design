package models;

import java.util.ArrayList;
import java.util.List;

public class Screen {
    private final String screenId;
    private final String name;
    private final Theater theater;
    private final List<Seat> seats = new ArrayList<>();
    private final List<Show> shows = new ArrayList<>();

    public Screen(String screenId, String name, Theater theater) {
        this.screenId = screenId;
        this.name = name;
        this.theater = theater;
    }

    public String getScreenId() { return screenId; }
    public String getName() { return name; }
    public Theater getTheater() { return theater; }
    public List<Seat> getSeats() { return seats; }
    public List<Show> getShows() { return shows; }
    public void addSeat(Seat seat) { seats.add(seat); }
    public void addShow(Show show) { shows.add(show); }
}
