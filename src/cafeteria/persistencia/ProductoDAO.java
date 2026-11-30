package cafeteria.persistencia;

import cafeteria.modelo.Bebida;
import cafeteria.modelo.CatalogoPorDefecto;
import cafeteria.modelo.Comida;
import cafeteria.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a la tabla de productos. Convierte cada fila en una Bebida o una
 * Comida según la columna "tipo".
 */
public class ProductoDAO {

    private static final String CREAR_TABLA =
            "CREATE TABLE IF NOT EXISTS productos ("
                    + " codigo TEXT PRIMARY KEY,"
                    + " nombre TEXT NOT NULL,"
                    + " precio REAL NOT NULL,"
                    + " tipo TEXT NOT NULL,"          // BEBIDA o COMIDA
                    + " tamano TEXT,"
                    + " caliente INTEGER,"
                    + " vegetariana INTEGER)";

    private final ConexionBD conexion;

    public ProductoDAO(ConexionBD conexion) {
        this.conexion = conexion;
    }

    /** Crea la tabla si no existe y la llena con la carta base cuando está vacía. */
    public void prepararTabla() throws PersistenciaException {
        try (Connection cn = conexion.abrir();
             Statement st = cn.createStatement()) {

            st.executeUpdate(CREAR_TABLA);
            try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM productos")) {
                if (rs.next() && rs.getInt(1) == 0) {
                    insertar(cn, CatalogoPorDefecto.productos());
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo preparar la tabla de productos", e);
        }
    }

    private void insertar(Connection cn, List<Producto> productos) throws SQLException {
        String sql = "INSERT INTO productos (codigo, nombre, precio, tipo, tamano, caliente, vegetariana)"
                + " VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            for (Producto p : productos) {
                ps.setString(1, p.getCodigo());
                ps.setString(2, p.getNombre());
                ps.setDouble(3, p.getPrecio());
                if (p instanceof Bebida) {
                    Bebida b = (Bebida) p;
                    ps.setString(4, "BEBIDA");
                    ps.setString(5, b.getTamano());
                    ps.setInt(6, b.isCaliente() ? 1 : 0);
                    ps.setNull(7, java.sql.Types.INTEGER);
                } else {
                    Comida c = (Comida) p;
                    ps.setString(4, "COMIDA");
                    ps.setNull(5, java.sql.Types.VARCHAR);
                    ps.setNull(6, java.sql.Types.INTEGER);
                    ps.setInt(7, c.isVegetariana() ? 1 : 0);
                }
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public List<Producto> listar() throws PersistenciaException {
        String sql = "SELECT codigo, nombre, precio, tipo, tamano, caliente, vegetariana"
                + " FROM productos ORDER BY tipo, nombre";
        List<Producto> productos = new ArrayList<>();

        try (Connection cn = conexion.abrir();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String codigo = rs.getString("codigo");
                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");
                if ("BEBIDA".equals(rs.getString("tipo"))) {
                    productos.add(new Bebida(codigo, nombre, precio,
                            rs.getString("tamano"), rs.getInt("caliente") == 1));
                } else {
                    productos.add(new Comida(codigo, nombre, precio, rs.getInt("vegetariana") == 1));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo leer el catálogo", e);
        }
        return productos;
    }
}
