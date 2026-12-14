package software.ulpgc.kata6;

import java.io.File;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqliteMovieRepository implements MovieRepository {
    private final String path;

    public SqliteMovieRepository(String path) {
        this.path = path;
    }

    @Override
    public List<Movie> findReleasedAfter(int year) {
        if (!new File(path).exists())
            throw new RepositoryException("No existe la base de datos: " + path);

        String sql = "SELECT title, year, genre FROM movies WHERE year > ?";
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:" + path);
             PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, year);
            try (ResultSet rs = st.executeQuery()) {
                List<Movie> movies = new ArrayList<>();
                while (rs.next()) movies.add(toMovie(rs));
                return movies;
            }
        } catch (SQLException e) {
            throw new RepositoryException("Error SQL: " + e.getMessage(), e);
        }
    }

    private Movie toMovie(ResultSet rs) throws SQLException {
        return new Movie(rs.getString("title"), rs.getInt("year"), rs.getString("genre"));
    }
}