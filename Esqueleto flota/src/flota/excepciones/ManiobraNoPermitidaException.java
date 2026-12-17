package flota.excepciones;

/**
 * Se lanza al pedir a un vehículo una maniobra imposible en su estado actual:
 * despegar dos veces, ganar altura en tierra o repostar en vuelo.
 *
 * <p>Es una excepción <strong>no comprobada</strong>: indica un error de programación,
 * no una situación excepcional del entorno.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public class ManiobraNoPermitidaException extends IllegalStateException {

    /** Identificador de versión para la serialización. */
    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con un mensaje.
     *
     * @param mensaje explicación del problema
     */
    public ManiobraNoPermitidaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Crea la excepción con un mensaje y la excepción que la provocó.
     *
     * @param mensaje explicación del problema
     * @param causa excepción original
     */
    public ManiobraNoPermitidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
