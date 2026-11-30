package cafeteria.modelo;

import java.util.List;

/**
 * Carta base de la cafetería. Sirve para llenar la base de datos la primera
 * vez y como respaldo si la base de datos no está disponible.
 */
public final class CatalogoPorDefecto {

    private CatalogoPorDefecto() {
    }

    public static List<Producto> productos() {
        return List.of(
                new Bebida("B01", "Tinto", 1.20, "Pequeño", true),
                new Bebida("B02", "Capuchino", 3.80, "Mediano", true),
                new Bebida("B03", "Chocolate", 2.90, "Mediano", true),
                new Bebida("B04", "Limonada de coco", 4.50, "Grande", false),
                new Comida("C01", "Croissant de almendras", 3.20, true),
                new Comida("C02", "Sándwich de pollo", 6.50, false),
                new Comida("C03", "Pandebono", 1.50, true),
                new Comida("C04", "Torta de zanahoria", 4.00, true)
        );
    }
}
