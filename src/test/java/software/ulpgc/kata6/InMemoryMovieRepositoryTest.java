package software.ulpgc.kata6;

class InMemoryMovieRepositoryTest extends MovieRepositoryContract {
    MovieRepository repository() { return new InMemoryMovieRepository(); }
}