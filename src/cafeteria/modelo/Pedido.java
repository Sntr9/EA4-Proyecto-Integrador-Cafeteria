package cafeteria.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Pedido de un cliente: una lista de productos y su subtotal.
 * El pedido no sabe nada de descuentos ni de la interfaz; solo guarda productos.
 */
public class Pedido {

    private final List<Producto> productos = new ArrayList<>();

    public void agregar(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("No se puede agregar un producto vacío");
        }
        productos.add(producto);
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }

    /** Suma los precios con un stream en lugar de un ciclo tradicional. */
    public double getSubtotal() {
        return productos.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
    }

    public int cantidad() {
        return productos.size();
    }

    public void limpiar() {
        productos.clear();
    }
}
