package cafeteria.descuento;

/**
 * Interfaz funcional: tiene un único método abstracto, así que se puede
 * implementar con una expresión lambda.
 *
 * Recibe el total del pedido y devuelve el valor del descuento.
 */
@FunctionalInterface
public interface CalculadoraDescuento {

    double calcular(double total);
}
