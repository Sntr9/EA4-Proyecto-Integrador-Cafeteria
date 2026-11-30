package cafeteria.descuento;

import java.time.LocalDateTime;

/**
 * Objeto inmutable con el resultado de un cálculo. Lo usan la vista para
 * mostrarlo y la capa de persistencia para guardarlo.
 */
public final class ResultadoDescuento {

    private final double montoInicial;
    private final double descuento;
    private final double totalFinal;
    private final String reglaAplicada;
    private final LocalDateTime fecha;

    public ResultadoDescuento(double montoInicial, double descuento, String reglaAplicada) {
        this.montoInicial = montoInicial;
        this.descuento = descuento;
        this.totalFinal = montoInicial - descuento;
        this.reglaAplicada = reglaAplicada;
        this.fecha = LocalDateTime.now();
    }

    public double getMontoInicial() {
        return montoInicial;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getTotalFinal() {
        return totalFinal;
    }

    public String getReglaAplicada() {
        return reglaAplicada;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    /** Porcentaje real descontado, útil para mostrarlo en pantalla. */
    public double getPorcentajeAplicado() {
        return montoInicial == 0 ? 0 : (descuento / montoInicial) * 100;
    }
}
