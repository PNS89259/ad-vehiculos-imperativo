package flota.excepciones;

/**
 * Se lanza al fijar una velocidad negativa o superior a la máxima del vehículo.
 *
 * <p>Es una excepción <strong>no comprobada</strong>.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public class VelocidadNoPermitidaException extends IllegalArgumentException {

    /** Identificador de versión para la serialización. */
    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con un mensaje.
     *
     * @param mensaje explicación del problema
     */
    public VelocidadNoPermitidaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Crea la excepción con un mensaje y la excepción que la provocó.
     *
     * @param mensaje explicación del problema
     * @param causa excepción original
     */
    public VelocidadNoPermitidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
