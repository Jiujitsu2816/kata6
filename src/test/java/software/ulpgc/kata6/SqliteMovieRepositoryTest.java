package software.ulpgc.kata6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SqliteMovieRepositoryTest extends MovieRepositoryContract {
    MovieRepository repository() { return new SqliteMovieRepository("movies.db"); }

    @Test void baseInexistente() {
        assertThrows(RepositoryException.class,
                () -> new SqliteMovieRepository("no-existe.db").findByGenre("SciFi"));
    }
}