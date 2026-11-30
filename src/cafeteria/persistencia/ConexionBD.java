package cafeteria.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Se encarga de abrir conexiones JDBC contra una base de datos SQLite local.
 * El archivo .db se crea solo la primera vez que se conecta.
 */
public class ConexionBD {

    private final String archivo;
    private final String url;

    public ConexionBD(String archivo) {
        this.archivo = archivo;
        this.url = "jdbc:sqlite:" + archivo;
    }

    /** Quien llame este método debe cerrar la conexión (idealmente con try-with-resources). */
    public Connection abrir() throws SQLException {
        return DriverManager.getConnection(url);
    }

    /**
     * Intenta conectarse y hace una consulta sencilla para confirmar que la
     * base responde. try-with-resources cierra ResultSet, Statement y
     * Connection automáticamente, haya error o no.
     */
    public EstadoConexion probarConexion() {
        try (Connection cn = abrir();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery("SELECT sqlite_version()")) {

            String version = rs.next() ? rs.getString(1) : "desconocida";
            return EstadoConexion.exitosa("Conexión exitosa a SQLite " + version
                    + " (archivo " + archivo + ")");

        } catch (SQLException e) {
            String mensaje = "ERROR DE CONEXIÓN: no fue posible conectar con la base de datos. "
                    + "Detalle: " + e.getMessage();
            if (e.getMessage() != null && e.getMessage().contains("No suitable driver")) {
                mensaje += ". Revise que lib/sqlite-jdbc-3.47.1.0.jar esté en el classpath.";
            }
            return EstadoConexion.fallida(mensaje);
        }
    }

    public String getArchivo() {
        return archivo;
    }
}
