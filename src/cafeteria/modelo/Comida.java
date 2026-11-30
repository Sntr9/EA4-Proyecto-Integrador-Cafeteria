package cafeteria.modelo;

/**
 * Comida de la carta. Hereda de Producto y agrega si es apta para vegetarianos.
 */
public class Comida extends Producto {

    private final boolean vegetariana;

    public Comida(String codigo, String nombre, double precio, boolean vegetariana) {
        super(codigo, nombre, precio);
        this.vegetariana = vegetariana;
    }

    public boolean isVegetariana() {
        return vegetariana;
    }

    @Override
    public String getCategoria() {
        return "Comida";
    }

    @Override
    protected String getDetalle() {
        return vegetariana ? "vegetariana" : "con proteína animal";
    }
}
