package cafeteria.persistencia;

import cafeteria.descuento.ResultadoDescuento;

/**
 * Cualquier lugar donde se pueda guardar el historial de pedidos.
 * Hoy hay dos implementaciones (SQLite y CSV); la vista trabaja con esta
 * interfaz y no con las clases concretas (inversión de dependencias).
 */
public interface RepositorioPedidos {

    /** Nombre corto para mostrar en pantalla, por ejemplo "SQLite". */
    String getNombre();

    /** Deja listo el almacenamiento (crear tabla, archivo, etc.). */
    default void preparar() throws PersistenciaException {
    }

    void guardar(ResultadoDescuento resultado) throws PersistenciaException;
}
