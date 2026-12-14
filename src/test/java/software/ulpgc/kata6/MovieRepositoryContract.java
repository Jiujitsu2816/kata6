package software.ulpgc.kata6;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

abstract class MovieRepositoryContract {
    abstract MovieRepository repository();
    @Test void encuentraLasDeCienciaFiccion() {
        assertEquals(List.of("The Matrix", "Inception"),
                repository().findByGenre("SciFi").stream().map(Movie::title).toList());
    }

    @Test void generoSinPeliculas() {
        assertTrue(repository().findByGenre("Western").isEmpty());
    }
    @Test void peliculasPosterioresA2000() {
        assertEquals(List.of("Inception"),
                repository().findReleasedAfter(2000).stream().map(Movie::title).toList());
    }
}