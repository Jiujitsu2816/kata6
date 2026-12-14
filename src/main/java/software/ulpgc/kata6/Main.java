package software.ulpgc.kata6;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        String source = args.length > 0 ? args[0] : "sqlite";
        String yearArg = args.length > 1 ? args[1] : "2000";

        int year;
        try {
            year = Integer.parseInt(yearArg);
        } catch (NumberFormatException e) {
            System.err.println("ERROR: el año debe ser un número: " + yearArg);
            return;
        }

        MovieRepository repo;
        if (source.equals("sqlite")) repo = new SqliteMovieRepository("movies.db");
        else if (source.equals("memory")) repo = new InMemoryMovieRepository();
        else {
            System.err.println("ERROR: origen desconocido '" + source + "' (usa sqlite o memory)");
            return;
        }

        System.out.println("== Origen: " + source + " | Posteriores a: " + year + " ==");
        try {
            List<Movie> movies = new MovieService(repo).findReleasedAfter(year);
            if (movies.isEmpty()) System.out.println("No hay películas posteriores a " + year);
            else movies.forEach(System.out::println);
        } catch (RepositoryException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}