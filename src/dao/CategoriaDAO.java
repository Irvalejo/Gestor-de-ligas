package dao;

import model.Categoria;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos para la entidad Categoria.
 * Proporciona operaciones CRUD sobre la tabla "categoria".
 */
public class CategoriaDAO {

    /**
     * Inserta una nueva categoría en la base de datos.
     *
     * @param categoria Objeto Categoria con los datos a guardar (sin idCategoria).
     * @return true si la inserción fue exitosa; false en caso contrario.
     */
    public boolean insertar(Categoria categoria) {
        String sql = "INSERT INTO categoria (codigo_categoria, nombre, edad_min, edad_max, " +
                "max_especiales, puntos_victoria, puntos_empate, puntos_derrota, id_liga) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, categoria.getCodigoCategoria());
            ps.setString(2, categoria.getNombre());
            ps.setInt(3, categoria.getEdadMin());
            ps.setInt(4, categoria.getEdadMax());
            ps.setInt(5, categoria.getMaxEspeciales());
            ps.setInt(6, categoria.getPuntosVictoria());
            ps.setInt(7, categoria.getPuntosEmpate());
            ps.setInt(8, categoria.getPuntosDerrota());
            ps.setInt(9, categoria.getIdLiga());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int idGenerado = rs.getInt(1);
                        categoria.setIdCategoria(idGenerado);
                    }
                }
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Actualiza una categoría existente en la base de datos.
     *
     * @param categoria Objeto Categoria con idCategoria establecido y datos actualizados.
     * @return true si la actualización fue exitosa; false en caso contrario.
     */
    public boolean actualizar(Categoria categoria) {
        String sql = "UPDATE categoria SET codigo_categoria = ?, nombre = ?, edad_min = ?, edad_max = ?, " +
                "max_especiales = ?, puntos_victoria = ?, puntos_empate = ?, puntos_derrota = ?, id_liga = ? " +
                "WHERE id_categoria = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categoria.getCodigoCategoria());
            ps.setString(2, categoria.getNombre());
            ps.setInt(3, categoria.getEdadMin());
            ps.setInt(4, categoria.getEdadMax());
            ps.setInt(5, categoria.getMaxEspeciales());
            ps.setInt(6, categoria.getPuntosVictoria());
            ps.setInt(7, categoria.getPuntosEmpate());
            ps.setInt(8, categoria.getPuntosDerrota());
            ps.setInt(9, categoria.getIdLiga());
            ps.setInt(10, categoria.getIdCategoria());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Elimina una categoría por su identificador.
     *
     * @param idCategoria Identificador de la categoría a eliminar.
     * @return true si la eliminación fue exitosa; false en caso contrario.
     */
    public boolean eliminar(int idCategoria) {
        String sql = "DELETE FROM categoria WHERE id_categoria = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCategoria);
            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Busca una categoría por su identificador.
     *
     * @param idCategoria Identificador de la categoría.
     * @return Objeto Categoria si se encontró; null en caso contrario.
     */
    public Categoria buscarPorId(int idCategoria) {
        String sql = "SELECT * FROM categoria WHERE id_categoria = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCategoria);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearCategoria(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Lista todas las categorías registradas.
     *
     * @return Lista de objetos Categoria.
     */
    public List<Categoria> listarTodas() {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categoria ORDER BY nombre";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Categoria categoria = mapearCategoria(rs);
                lista.add(categoria);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    /**
     * Busca categorías por nombre utilizando coincidencia parcial.
     *
     * @param nombreFiltro Texto a buscar en el nombre.
     * @return Lista de categorías que coinciden con el filtro.
     */
    public List<Categoria> buscarPorNombre(String nombreFiltro) {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categoria WHERE nombre LIKE ? ORDER BY nombre";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + nombreFiltro + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Categoria categoria = mapearCategoria(rs);
                    lista.add(categoria);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    /**
     * Lista las categorías pertenecientes a una liga específica.
     *
     * @param idLiga Identificador de la liga.
     * @return Lista de categorías asociadas a la liga.
     */
    public List<Categoria> listarPorLiga(int idLiga) {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categoria WHERE id_liga = ? ORDER BY nombre";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idLiga);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Categoria categoria = mapearCategoria(rs);
                    lista.add(categoria);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    /**
     * Convierte una fila del ResultSet en un objeto Categoria.
     *
     * @param rs ResultSet posicionado en la fila a leer.
     * @return Objeto Categoria con los datos de la fila.
     * @throws SQLException Si ocurre un error al leer el ResultSet.
     */
    private Categoria mapearCategoria(ResultSet rs) throws SQLException {
        Categoria categoria = new Categoria();

        categoria.setIdCategoria(rs.getInt("id_categoria"));
        categoria.setCodigoCategoria(rs.getString("codigo_categoria"));
        categoria.setNombre(rs.getString("nombre"));
        categoria.setEdadMin(rs.getInt("edad_min"));
        categoria.setEdadMax(rs.getInt("edad_max"));
        categoria.setMaxEspeciales(rs.getInt("max_especiales"));
        categoria.setPuntosVictoria(rs.getInt("puntos_victoria"));
        categoria.setPuntosEmpate(rs.getInt("puntos_empate"));
        categoria.setPuntosDerrota(rs.getInt("puntos_derrota"));
        categoria.setIdLiga(rs.getInt("id_liga"));

        return categoria;
    }


    public int obtenerSiguienteCodigoNumerico() {
        String sql = "SELECT COALESCE(MAX(CAST(codigo_categoria AS UNSIGNED)), 0) + 1 AS next_code FROM categoria";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("next_code");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1;
    }

}
