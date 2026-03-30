package models;

import java.util.List;

public class Movie {
    private final String movieId;
    private final String title;
    private final int durationMins;
    private final List<String> languages;
    private final String genre;

    public Movie(String movieId, String title, int durationMins,
                 List<String> languages, String genre) {
        this.movieId = movieId;
        this.title = title;
        this.durationMins = durationMins;
        this.languages = languages;
        this.genre = genre;
    }

    public String getMovieId() { return movieId; }
    public String getTitle() { return title; }
    public int getDurationMins() { return durationMins; }
    public List<String> getLanguages() { return languages; }
    public String getGenre() { return genre; }
}
