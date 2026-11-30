package cafeteria.modelo;

import java.util.Locale;

/**
 * Clase base de todo lo que se vende en la cafetería.
 * Es abstracta porque no existe un "producto" genérico: siempre es una
 * bebida o una comida, y cada una se describe a su manera (polimorfismo).
 */
public abstract class Producto {

    private final String codigo;
    private final String nombre;
    private final double precio;

    protected Producto(String codigo, String nombre, double precio) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El producto necesita un nombre");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    /** Cada subclase dice a qué categoría pertenece. */
    public abstract String getCategoria();

    /** Detalle propio de cada tipo de producto (tamaño, si es vegetariano, etc.). */
    protected abstract String getDetalle();

    /** Método común que se apoya en los métodos que redefine cada subclase. */
    public String describir() {
        return String.format(Locale.US, "[%s] %s (%s) - $%.2f",
                getCategoria(), nombre, getDetalle(), precio);
    }

    @Override
    public String toString() {
        return describir();
    }
}
