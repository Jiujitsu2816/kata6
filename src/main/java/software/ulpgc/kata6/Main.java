package software.ulpgc.kata6;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        String source = args.length > 0 ? args[0] : "sqlite";
        String genre  = args.length > 1 ? args[1] : "SciFi";

        MovieRepository repo = source.equals("memory")
                ? new InMemoryMovieRepository()
                : new SqliteMovieRepository("movies.db");

        System.out.println("== Origen: " + source + " | Género: " + genre + " ==");
        try {
            List<Movie> movies = new MovieService(repo).findByGenre(genre);
            if (movies.isEmpty()) System.out.println("No hay películas del género " + genre);
            else movies.forEach(System.out::println);
        } catch (RepositoryException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}