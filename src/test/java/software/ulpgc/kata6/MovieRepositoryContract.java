package software.ulpgc.kata6;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

abstract class MovieRepositoryContract {
    abstract MovieRepository repository();

    @Test void peliculasPosterioresA2000() {
        assertEquals(List.of("Inception"),
                repository().findReleasedAfter(2000).stream().map(Movie::title).toList());
    }
}