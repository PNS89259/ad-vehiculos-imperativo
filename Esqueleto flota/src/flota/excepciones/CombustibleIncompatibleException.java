package flota.excepciones;

import flota.TipoCombustible;

/**
 * Se lanza al intentar repostar un combustible distinto del que admite el depósito.
 *
 * <p>Es una excepción <strong>comprobada</strong> y guarda los dos tipos implicados,
 * para que quien la capture pueda dar un mensaje útil.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public class CombustibleIncompatibleException extends Exception {

    /** Identificador de versión para la serialización. */
    private static final long serialVersionUID = 1L;

    /** Combustible que admitía el depósito. */
    private final TipoCombustible esperado;
    /** Combustible que se intentó repostar. */
    private final TipoCombustible recibido;

    /**
     * Crea la excepción indicando qué combustible se esperaba y cuál se recibió.
     *
     * @param esperado el que admite el depósito
     * @param recibido el que se intentó echar
     */
    public CombustibleIncompatibleException(TipoCombustible esperado, TipoCombustible recibido) {
        super("El depósito admite " + esperado + " y se intentó repostar " + recibido);
        this.esperado = esperado;
        this.recibido = recibido;
    }

    /**
     * Crea la excepción con un mensaje propio y la excepción que la provocó.
     *
     * @param mensaje explicación del problema
     * @param causa excepción original
     */
    public CombustibleIncompatibleException(String mensaje, Throwable causa) {
        super(mensaje, causa);
        this.esperado = null;
        this.recibido = null;
    }

    /**
     * Devuelve el combustible que admitía el depósito.
     *
     * @return el tipo esperado, o {@code null} si no se indicó
     */
    public TipoCombustible getEsperado() {
        return esperado;
    }

    /**
     * Devuelve el combustible que se intentó repostar.
     *
     * @return el tipo recibido, o {@code null} si no se indicó
     */
    public TipoCombustible getRecibido() {
        return recibido;
    }
}
