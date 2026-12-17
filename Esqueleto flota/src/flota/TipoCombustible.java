package flota;

/**
 * Tipos de combustible admitidos por los vehículos de la flota.
 *
 * <p>Cada constante lleva asociado un código de una letra, que es el que aparece
 * en los datos de partida, y una descripción legible para los listados.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public enum TipoCombustible {

    /** Gasolina sin plomo de 95 octanos. */
    GASOLINA('G', "Gasolina 95"),
    /** Gasóleo de automoción. */
    GASOLEO('D', "Gasóleo A"),
    /** Queroseno de aviación. */
    QUEROSENO('Q', "Queroseno Jet A-1");

    /** Código de una letra usado en los datos de partida. */
    private final char codigo;
    /** Descripción legible del combustible. */
    private final String descripcion;

    /**
     * Crea una constante del enumerado.
     *
     * @param codigo código de una letra usado en los datos de partida
     * @param descripcion descripción legible
     */
    private TipoCombustible(char codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    /**
     * Devuelve el código de una letra con el que este combustible aparece en los datos de partida.
     *
     * @return el código, por ejemplo {@code 'G'} para la gasolina
     */
    public char getCodigo() {
        return codigo;
    }

    /**
     * Devuelve la descripción legible de este combustible.
     *
     * @return la descripción, por ejemplo {@code "Gasolina 95"}
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Busca el tipo de combustible que corresponde a un código.
     *
     * @param codigo código de una letra, tal y como aparece en los datos de partida
     * @return la constante correspondiente
     * @throws IllegalArgumentException si ningún tipo de combustible usa ese código
     */
    public static TipoCombustible desdeCodigo(char codigo) {
        for (TipoCombustible tipo : values()) {
            if (tipo.codigo == codigo) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Código de combustible desconocido: " + codigo);
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
