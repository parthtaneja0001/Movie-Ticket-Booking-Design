package services;

import models.*;

import java.util.List;
import java.util.stream.Collectors;

// SRP: only handles read/search operations
public class SearchService {

    public List<Movie> getMovies(City city) {
        return city.getTheaters().stream()
                .flatMap(t -> t.getScreens().stream())
                .flatMap(s -> s.getShows().stream())
                .map(Show::getMovie)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<Theater> getTheaters(City city) {
        return city.getTheaters();
    }

    public List<Show> getShows(City city, Movie movie) {
        return city.getTheaters().stream()
                .flatMap(t -> t.getScreens().stream())
                .flatMap(s -> s.getShows().stream())
                .filter(show -> show.getMovie().equals(movie))
                .collect(Collectors.toList());
    }
}
