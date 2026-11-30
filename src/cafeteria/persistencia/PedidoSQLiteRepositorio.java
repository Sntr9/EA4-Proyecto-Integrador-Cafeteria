package cafeteria.persistencia;

import cafeteria.descuento.ResultadoDescuento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Guarda cada cálculo en la tabla "pedidos" de SQLite.
 */
public class PedidoSQLiteRepositorio implements RepositorioPedidos {

    private static final String CREAR_TABLA =
            "CREATE TABLE IF NOT EXISTS pedidos ("
                    + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + " fecha TEXT NOT NULL,"
                    + " monto_inicial REAL NOT NULL,"
                    + " descuento REAL NOT NULL,"
                    + " total_final REAL NOT NULL,"
                    + " regla TEXT NOT NULL)";

    private final ConexionBD conexion;

    public PedidoSQLiteRepositorio(ConexionBD conexion) {
        this.conexion = conexion;
    }

    @Override
    public String getNombre() {
        return "SQLite (" + conexion.getArchivo() + ")";
    }

    @Override
    public void preparar() throws PersistenciaException {
        try (Connection cn = conexion.abrir();
             Statement st = cn.createStatement()) {
            st.executeUpdate(CREAR_TABLA);
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo crear la tabla de pedidos", e);
        }
    }

    @Override
    public void guardar(ResultadoDescuento r) throws PersistenciaException {
        String sql = "INSERT INTO pedidos (fecha, monto_inicial, descuento, total_final, regla)"
                + " VALUES (?, ?, ?, ?, ?)";
        try (Connection cn = conexion.abrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, r.getFecha().toString());
            ps.setDouble(2, r.getMontoInicial());
            ps.setDouble(3, r.getDescuento());
            ps.setDouble(4, r.getTotalFinal());
            ps.setString(5, r.getReglaAplicada());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo guardar el pedido en SQLite", e);
        }
    }

    /** Cantidad de pedidos guardados, se usa para informar al usuario. */
    public int contar() throws PersistenciaException {
        try (Connection cn = conexion.abrir();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM pedidos")) {
            return rs.next() ? rs.getInt(1) : 0;
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo contar los pedidos", e);
        }
    }
}
