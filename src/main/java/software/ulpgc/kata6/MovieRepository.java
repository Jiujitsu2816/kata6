package software.ulpgc.kata6;

import java.util.List;

public interface MovieRepository {
    List<Movie> findByGenre(String genre);
    List<Movie> findReleasedAfter(int year);
}