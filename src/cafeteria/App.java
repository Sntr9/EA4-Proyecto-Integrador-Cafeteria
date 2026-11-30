package cafeteria;

import cafeteria.descuento.DescuentoPorMonto;
import cafeteria.descuento.ReglaDescuento;
import cafeteria.descuento.ServicioDescuentos;
import cafeteria.persistencia.ConexionBD;
import cafeteria.persistencia.PedidoCSVRepositorio;
import cafeteria.persistencia.PedidoSQLiteRepositorio;
import cafeteria.persistencia.ProductoDAO;
import cafeteria.persistencia.RepositorioPedidos;
import cafeteria.vista.VentanaCafeteria;

import javax.swing.SwingUtilities;
import java.nio.file.Paths;
import java.util.List;

/**
 * Punto de entrada. Arma las dependencias y abre la ventana.
 */
public class App {

    public static void main(String[] args) {
        // Para sumar una promoción nueva solo se agrega a esta lista.
        List<ReglaDescuento> reglas = List.of(
                new DescuentoPorMonto(10, 0.15),
                new DescuentoPorMonto(50, 0.20));

        ServicioDescuentos servicio = new ServicioDescuentos(reglas);
        ConexionBD conexion = new ConexionBD("cafeteria.db");
        ProductoDAO productoDAO = new ProductoDAO(conexion);
        List<RepositorioPedidos> repositorios = List.of(
                new PedidoSQLiteRepositorio(conexion),
                new PedidoCSVRepositorio(Paths.get("pedidos.csv")));

        SwingUtilities.invokeLater(() ->
                new VentanaCafeteria(servicio, conexion, productoDAO, repositorios).setVisible(true));
    }
}
