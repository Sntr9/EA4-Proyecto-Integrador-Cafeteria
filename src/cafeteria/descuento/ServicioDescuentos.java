package cafeteria.descuento;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Calcula el total a pagar a partir de las reglas registradas.
 *
 * El servicio depende de la abstracción ReglaDescuento y no de clases
 * concretas. Si mañana la cafetería quiere un "martes de café", basta con
 * crear la regla y pasarla en la lista; esta clase queda igual.
 *
 * Cuando varias reglas aplican, se queda con la que más favorece al cliente
 * (los descuentos no se acumulan).
 */
public class ServicioDescuentos {

    private final List<ReglaDescuento> reglas;

    public ServicioDescuentos(List<ReglaDescuento> reglas) {
        this.reglas = new ArrayList<>(reglas);
    }

    public ResultadoDescuento calcular(double total) {
        if (Double.isNaN(total) || total < 0) {
            throw new IllegalArgumentException("El monto debe ser un número mayor o igual a 0");
        }

        // Programación funcional: se filtran las reglas que aplican y se
        // escoge la de mayor descuento usando un Comparator construido con lambda.
        Optional<ReglaDescuento> mejorRegla = reglas.stream()
                .filter(regla -> regla.calcularDescuento(total) > 0)
                .max(Comparator.comparingDouble(regla -> regla.calcularDescuento(total)));

        double descuento = mejorRegla.map(regla -> regla.calcularDescuento(total)).orElse(0.0);
        String nombre = mejorRegla.map(ReglaDescuento::getNombre).orElse("Sin descuento (0 %)");

        return new ResultadoDescuento(redondear(total), redondear(descuento), nombre);
    }

    public List<ReglaDescuento> getReglas() {
        return Collections.unmodifiableList(reglas);
    }

    /** Redondeo a dos decimales para evitar valores como 3.7499999. */
    private static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
