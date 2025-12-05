package dao;

import model.Liga;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos para la entidad Liga.
 * Proporciona operaciones CRUD sobre la tabla "liga".
 */
public class LigaDAO {

    /**
     * Inserta una nueva liga en la base de datos.
     *
     * @param liga Objeto Liga con los datos a guardar (sin idLiga).
     * @return true si la inserción fue exitosa; false en caso contrario.
     */
    public boolean insertar(Liga liga) {
        String sql = "INSERT INTO liga (codigo_liga, nombre, descripcion, logo_path, fecha_creacion, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, liga.getCodigoLiga());
            ps.setString(2, liga.getNombre());
            ps.setString(3, liga.getDescripcion());
            ps.setString(4, liga.getLogoPath());

            // Manejo de fecha (YYYY-MM-DD) -> java.sql.Date
            if (liga.getFechaCreacion() != null && !liga.getFechaCreacion().isEmpty()) {
                ps.setDate(5, Date.valueOf(liga.getFechaCreacion()));
            } else {
                ps.setNull(5, Types.DATE);
            }

            ps.setString(6, liga.getEstado());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                // Recupera el ID generado automáticamente
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int idGenerado = rs.getInt(1);
                        liga.setIdLiga(idGenerado);
                    }
                }
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace(); // Se recomienda reemplazar por un sistema de logging
        }

        return false;
    }

    /**
     * Actualiza una liga existente en la base de datos.
     *
     * @param liga Objeto Liga con el idLiga establecido y los datos actualizados.
     * @return true si la actualización fue exitosa; false en caso contrario.
     */
    public boolean actualizar(Liga liga) {
        String sql = "UPDATE liga SET codigo_liga = ?, nombre = ?, descripcion = ?, "
                + "logo_path = ?, fecha_creacion = ?, estado = ? "
                + "WHERE id_liga = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, liga.getCodigoLiga());
            ps.setString(2, liga.getNombre());
            ps.setString(3, liga.getDescripcion());
            ps.setString(4, liga.getLogoPath());

            if (liga.getFechaCreacion() != null && !liga.getFechaCreacion().isEmpty()) {
                ps.setDate(5, Date.valueOf(liga.getFechaCreacion()));
            } else {
                ps.setNull(5, Types.DATE);
            }

            ps.setString(6, liga.getEstado());
            ps.setInt(7, liga.getIdLiga());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Elimina una liga de la base de datos por su ID.
     *
     * @param idLiga Identificador de la liga a eliminar.
     * @return true si la eliminación fue exitosa; false en caso contrario.
     */
    public boolean eliminar(int idLiga) {
        String sql = "DELETE FROM liga WHERE id_liga = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idLiga);
            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Busca una liga por su identificador.
     *
     * @param idLiga Identificador de la liga.
     * @return Objeto Liga si se encontró; null en caso contrario.
     */
    public Liga buscarPorId(int idLiga) {
        String sql = "SELECT * FROM liga WHERE id_liga = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idLiga);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearLiga(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Obtiene la lista completa de ligas registradas.
     *
     * @return Lista de objetos Liga.
     */
    public List<Liga> listarTodas() {
        List<Liga> lista = new ArrayList<>();
        String sql = "SELECT * FROM liga ORDER BY nombre";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Liga liga = mapearLiga(rs);
                lista.add(liga);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    /**
     * Busca ligas por nombre utilizando coincidencia parcial (LIKE).
     *
     * @param nombreFiltro Texto a buscar en el nombre de la liga.
     * @return Lista de ligas que coinciden con el filtro.
     */
    public List<Liga> buscarPorNombre(String nombreFiltro) {
        List<Liga> lista = new ArrayList<>();
        String sql = "SELECT * FROM liga WHERE nombre LIKE ? ORDER BY nombre";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + nombreFiltro + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Liga liga = mapearLiga(rs);
                    lista.add(liga);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    /**
     * Convierte una fila del ResultSet en un objeto Liga.
     *
     * @param rs ResultSet posicionado en la fila a leer.
     * @return Objeto Liga con los datos de la fila.
     * @throws SQLException Si ocurre un error al leer el ResultSet.
     */
    private Liga mapearLiga(ResultSet rs) throws SQLException {
        Liga liga = new Liga();

        liga.setIdLiga(rs.getInt("id_liga"));
        liga.setCodigoLiga(rs.getInt("codigo_liga"));
        liga.setNombre(rs.getString("nombre"));
        liga.setDescripcion(rs.getString("descripcion"));
        liga.setLogoPath(rs.getString("logo_path"));

        Date fecha = rs.getDate("fecha_creacion");
        liga.setFechaCreacion(fecha != null ? fecha.toString() : null);

        liga.setEstado(rs.getString("estado"));

        return liga;
    }

    public int obtenerSiguienteCodigo() {
        String sql = "SELECT COALESCE(MAX(codigo_liga), 0) + 1 AS next_code FROM liga";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("next_code");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1; // valor por defecto
    }

}
