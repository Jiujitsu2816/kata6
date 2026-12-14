package software.ulpgc.kata6;

public class Main {
    public static void main(String[] args) {
        String source = args.length > 0 ? args[0] : "sqlite";
        String genre  = args.length > 1 ? args[1] : "SciFi";

        MovieRepository repo = source.equals("memory")
                ? new InMemoryMovieRepository()
                : new SqliteMovieRepository("movies.db");

        System.out.println("== Origen: " + source + " | Género: " + genre + " ==");
        try {
            new MovieService(repo).printGenre(genre);
        } catch (RuntimeException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}