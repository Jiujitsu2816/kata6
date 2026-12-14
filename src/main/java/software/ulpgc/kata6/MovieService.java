package software.ulpgc.kata6;

public class MovieService {
    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }

    public void printGenre(String genre) {
        repository.findByGenre(genre).forEach(System.out::println);
    }
}