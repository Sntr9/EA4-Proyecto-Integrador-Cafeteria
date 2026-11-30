package cafeteria;

import cafeteria.descuento.CalculadoraDescuento;
import cafeteria.descuento.DescuentoPorMonto;
import cafeteria.descuento.ResultadoDescuento;
import cafeteria.descuento.ServicioDescuentos;
import cafeteria.modelo.Bebida;
import cafeteria.modelo.Comida;
import cafeteria.modelo.Pedido;

import java.util.List;
import java.util.Locale;

/**
 * Versión de consola (Unidad 2) para probar la lógica de descuentos
 * antes de construir la interfaz gráfica.
 */
public class App {

    public static void main(String[] args) {
        // Lambda pedida en la actividad: si el total es > $10 aplica 15 %, si no 0 %
        CalculadoraDescuento quincePorCiento = total -> total > 10 ? total * 0.15 : 0.0;
        System.out.printf(Locale.US, "Lambda directa sobre $12.00 -> descuento $%.2f%n",
                quincePorCiento.calcular(12));

        ServicioDescuentos servicio = new ServicioDescuentos(List.of(
                new DescuentoPorMonto(10, 0.15)));

        Pedido pedido = new Pedido();
        pedido.agregar(new Bebida("B01", "Capuchino", 3.80, "Mediano", true));
        pedido.agregar(new Comida("C01", "Croissant de almendras", 3.20, true));
        pedido.agregar(new Comida("C02", "Sándwich de pollo", 6.50, false));

        pedido.getProductos().forEach(p -> System.out.println("  " + p.describir()));

        for (double monto : new double[]{pedido.getSubtotal(), 8.00, 10.00}) {
            ResultadoDescuento r = servicio.calcular(monto);
            System.out.printf(Locale.US, "Total $%.2f | %s | descuento $%.2f | a pagar $%.2f%n",
                    r.getMontoInicial(), r.getReglaAplicada(), r.getDescuento(), r.getTotalFinal());
        }
    }
}
