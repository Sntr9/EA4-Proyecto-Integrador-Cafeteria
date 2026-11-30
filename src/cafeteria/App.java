package cafeteria;

import cafeteria.descuento.DescuentoPorMonto;
import cafeteria.descuento.ReglaDescuento;
import cafeteria.descuento.ServicioDescuentos;
import cafeteria.modelo.CatalogoPorDefecto;
import cafeteria.vista.VentanaCafeteria;

import javax.swing.SwingUtilities;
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

        SwingUtilities.invokeLater(() ->
                new VentanaCafeteria(servicio, CatalogoPorDefecto.productos()).setVisible(true));
    }
}
