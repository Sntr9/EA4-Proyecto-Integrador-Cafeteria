package cafeteria.modelo;

/**
 * Bebida de la carta. Hereda de Producto y agrega el tamaño y si se sirve caliente.
 */
public class Bebida extends Producto {

    private final String tamano;
    private final boolean caliente;

    public Bebida(String codigo, String nombre, double precio, String tamano, boolean caliente) {
        super(codigo, nombre, precio);
        this.tamano = tamano;
        this.caliente = caliente;
    }

    public String getTamano() {
        return tamano;
    }

    public boolean isCaliente() {
        return caliente;
    }

    @Override
    public String getCategoria() {
        return "Bebida";
    }

    @Override
    protected String getDetalle() {
        return tamano + (caliente ? ", caliente" : ", fría");
    }
}
