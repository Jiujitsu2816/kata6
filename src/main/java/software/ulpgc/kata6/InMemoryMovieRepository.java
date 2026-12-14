package software.ulpgc.kata6;

import java.util.List;

public class InMemoryMovieRepository implements MovieRepository {
    private final List<Movie> movies = List.of(
            new Movie("The Matrix", 1999, "SciFi"),
            new Movie("Inception", 2010, "SciFi"),
            new Movie("The Godfather", 1972, "Drama"),
            new Movie("Toy Story", 1995, "Animation"));

    @Override
    public List<Movie> findByGenre(String genre) {
        return movies.stream().filter(m -> m.genre().equals(genre)).toList();
    }

    @Override
    public List<Movie> findReleasedAfter(int year) {
        return movies.stream().filter(m -> m.year() > year).toList();
    }
}