package flota.excepciones;

/**
 * Se lanza cuando se pide a una batería más energía de la que tiene almacenada.
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public class CargaInsuficienteException extends Exception {

    /** Identificador de versión para la serialización. */
    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con un mensaje.
     *
     * @param mensaje explicación del problema
     */
    public CargaInsuficienteException(String mensaje) {
        super(mensaje);
    }

    /**
     * Crea la excepción con un mensaje y la excepción que la provocó.
     *
     * @param mensaje explicación del problema
     * @param causa excepción original
     */
    public CargaInsuficienteException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
