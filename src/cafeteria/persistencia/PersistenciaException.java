package cafeteria.persistencia;

/**
 * Excepción propia de la capa de datos. Envuelve SQLException o IOException
 * para que la vista no tenga que conocer los detalles de cada tecnología.
 */
public class PersistenciaException extends Exception {

    private static final long serialVersionUID = 1L;

    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje + ": " + causa.getMessage(), causa);
    }
}
