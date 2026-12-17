package flota.excepciones;

/**
 * Se lanza cuando una matrícula no cumple el formato oficial español.
 *
 * <p>Es una excepción <strong>comprobada</strong>: crear un vehículo con una matrícula
 * incorrecta es un error previsible del que quien llama debe hacerse cargo.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public class MatriculaInvalidaException extends Exception {

    /** Identificador de versión para la serialización. */
    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con un mensaje.
     *
     * @param mensaje explicación del problema
     */
    public MatriculaInvalidaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Crea la excepción con un mensaje y la excepción que la provocó.
     *
     * @param mensaje explicación del problema
     * @param causa excepción original
     */
    public MatriculaInvalidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
