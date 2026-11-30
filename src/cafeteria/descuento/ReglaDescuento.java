package cafeteria.descuento;

/**
 * Contrato que cumple cualquier regla de descuento de la cafetería.
 *
 * Principio abierto/cerrado: para agregar una promoción nueva se crea otra
 * clase (o instancia) que implemente esta interfaz y se registra en la lista
 * de reglas. El servicio que calcula el total no se toca.
 */
public interface ReglaDescuento {

    /** Nombre legible de la regla, se muestra en la interfaz. */
    String getNombre();

    /**
     * Devuelve cuánto dinero se descuenta sobre el total recibido.
     * Si la regla no aplica, debe devolver 0.
     */
    double calcularDescuento(double total);
}
