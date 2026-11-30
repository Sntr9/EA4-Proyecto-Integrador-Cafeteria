package cafeteria.persistencia;

/**
 * Resultado de intentar la conexión: si funcionó y el mensaje para el usuario.
 */
public final class EstadoConexion {

    private final boolean exitosa;
    private final String mensaje;

    private EstadoConexion(boolean exitosa, String mensaje) {
        this.exitosa = exitosa;
        this.mensaje = mensaje;
    }

    public static EstadoConexion exitosa(String mensaje) {
        return new EstadoConexion(true, mensaje);
    }

    public static EstadoConexion fallida(String mensaje) {
        return new EstadoConexion(false, mensaje);
    }

    public boolean isExitosa() {
        return exitosa;
    }

    public String getMensaje() {
        return mensaje;
    }
}
