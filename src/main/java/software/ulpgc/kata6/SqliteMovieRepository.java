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
    public List<Movie> findByGenre(String genre) {
        return query("SELECT title, year, genre FROM movies WHERE genre = ?", genre);
    }

    @Override
    public List<Movie> findReleasedAfter(int year) {
        return query("SELECT title, year, genre FROM movies WHERE year > ?", year);
    }

    private List<Movie> query(String sql, Object param) {
        if (!new File(path).exists())
            throw new RepositoryException("No existe la base de datos: " + path);
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:" + path);
             PreparedStatement st = conn.prepareStatement(sql)) {
            st.setObject(1, param);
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