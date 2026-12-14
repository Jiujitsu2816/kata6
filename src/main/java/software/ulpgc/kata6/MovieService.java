package software.ulpgc.kata6;

import java.util.List;

public class MovieService {
    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }

    public List<Movie> findReleasedAfter(int year) {
        return repository.findReleasedAfter(year);
    }
    public List<Movie> findByGenre(String genre) {
        return repository.findByGenre(genre);
    }
}