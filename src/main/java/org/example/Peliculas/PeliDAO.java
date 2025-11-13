package org.example.Peliculas;
import org.example.common.DAO;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PeliDAO implements DAO<Peli> {

    private final DataSource dataSource;

    public PeliDAO(DataSource ds) {
        this.dataSource = ds;
    }


    private Peli mapper(ResultSet rs) throws SQLException {
        return new Peli(
                rs.getInt("id"),
                rs.getString("titulo"),
                rs.getString("genero"),
                rs.getInt("año"),
                rs.getString("director")
        );
    }
    @Override
    public Optional<Peli> save(Peli peli) {
        String sql = "INSERT INTO pelicula VALUES (0,?,?,?,?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            pst.setString(1, peli.getTitulo());
            pst.setInt(2, peli.getAño());
            pst.setString(3, peli.getGenero());
            pst.setString(4, peli.getDirector());

            int res = pst.executeUpdate();
            if (res > 0) {
                ResultSet keys = pst.getGeneratedKeys();
                if (keys.next()) {
                    peli.setId(keys.getInt(1));
                }
                return Optional.of(peli);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }
    public int countPeliculas() {
        String sql = "SELECT COUNT(*) FROM pelicula";
        try (Connection conn = dataSource.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }


    public boolean renamePeli(int id, String nuevoTitulo) {
        String sql = "UPDATE pelicula SET titulo=? WHERE id=?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, nuevoTitulo);
            pst.setInt(2, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public Optional<Peli> update(Peli peli) {
        String sql = "UPDATE pelicula SET titulo=?, año=?, genero=?, director=? WHERE id=?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, peli.getTitulo());
            pst.setInt(2, peli.getAño());
            pst.setString(3, peli.getGenero());
            pst.setString(4, peli.getDirector());
            pst.setInt(5, peli.getId());
            int res = pst.executeUpdate();
            return res > 0 ? Optional.of(peli) : Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Peli> delete(Peli peli) {
        String sql = "DELETE FROM pelicula WHERE id=?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, peli.getId());
            int res = pst.executeUpdate();
            return res > 0 ? Optional.of(peli) : Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Peli> findAll() {
        List<Peli> lista = new ArrayList<>();
        String sql = "SELECT * FROM pelicula";
        try (Connection conn = dataSource.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapper(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    @Override
    public Optional<Peli> findById(Integer id) {
        String sql = "SELECT * FROM pelicula WHERE id=?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) return Optional.of(mapper(rs));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }
}
