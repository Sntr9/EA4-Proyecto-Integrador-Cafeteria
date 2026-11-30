package cafeteria.descuento;

import java.util.Locale;

/**
 * Regla que aplica un porcentaje cuando el total supera un monto mínimo.
 * La lógica vive en una expresión lambda guardada en un campo de tipo
 * CalculadoraDescuento.
 *
 * Ejemplo de la actividad: si el total es mayor a $10 se aplica el 15 %,
 * si no, el 0 %.
 */
public class DescuentoPorMonto implements ReglaDescuento {

    private final double montoMinimo;
    private final double porcentaje;
    private final CalculadoraDescuento calculadora;

    /**
     * @param montoMinimo el total debe ser mayor a este valor para que aplique
     * @param porcentaje  porcentaje expresado como fracción (0.15 = 15 %)
     */
    public DescuentoPorMonto(double montoMinimo, double porcentaje) {
        if (montoMinimo < 0 || porcentaje < 0 || porcentaje > 1) {
            throw new IllegalArgumentException("Monto mínimo o porcentaje fuera de rango");
        }
        this.montoMinimo = montoMinimo;
        this.porcentaje = porcentaje;

        // Expresión lambda que calcula el descuento:
        // total > mínimo -> total * porcentaje; en otro caso -> 0
        this.calculadora = total -> total > montoMinimo ? total * porcentaje : 0.0;
    }

    @Override
    public String getNombre() {
        return String.format(Locale.US, "%.0f%% en compras mayores a $%.2f",
                porcentaje * 100, montoMinimo);
    }

    @Override
    public double calcularDescuento(double total) {
        return calculadora.calcular(total);
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public double getMontoMinimo() {
        return montoMinimo;
    }
}
