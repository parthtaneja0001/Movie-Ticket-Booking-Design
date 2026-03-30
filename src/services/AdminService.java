package services;

import models.*;

import java.time.LocalDateTime;

public class AdminService {

    public void addMovie(Movie movie) {
        System.out.println("Added movie: " + movie.getTitle());
    }

    public void addTheater(Theater theater) {
        theater.getCity().addTheater(theater);
        System.out.println("Added theater: " + theater.getName());
    }

    public void addScreen(Theater theater, Screen screen) {
        theater.addScreen(screen);
        System.out.println("Added screen: " + screen.getName() + " to " + theater.getName());
    }

    public void addShow(Show show) {
        Screen screen = show.getScreen();
        // create a ShowSeat for each physical seat in the screen
        for (Seat seat : screen.getSeats()) {
            ShowSeat showSeat = new ShowSeat(seat, seat.getBasePrice());
            show.addShowSeat(showSeat);
        }
        screen.addShow(show);
        System.out.println("Added show: " + show.getMovie().getTitle()
                + " at " + show.getStartTime());
    }

    public boolean validateShowTiming(Screen screen, LocalDateTime startTime, int durationMins) {
        LocalDateTime endTime = startTime.plusMinutes(durationMins);
        return screen.getShows().stream().noneMatch(existing -> {
            LocalDateTime existingEnd = existing.getStartTime()
                    .plusMinutes(existing.getMovie().getDurationMins());
            return startTime.isBefore(existingEnd) && endTime.isAfter(existing.getStartTime());
        });
    }
}
