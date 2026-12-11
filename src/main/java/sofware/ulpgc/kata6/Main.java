package sofware.ulpgc.kata6;

public class Main {
    public static void main(String[] args) {
        MovieRepository repo = args.length > 0 && args[0].equals("memory")
                ? new InMemoryMovieRepository()
                : new SqliteMovieRepository("movies.db");
        try {
            new MovieService(repo).printGenre("SciFi");
        } catch (RuntimeException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}