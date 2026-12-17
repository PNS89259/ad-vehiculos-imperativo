package flota;

import flota.excepciones.CombustibleIncompatibleException;
import flota.excepciones.MatriculaInvalidaException;
import flota.excepciones.CargaInsuficienteException;

/**
 * Coche híbrido: tiene depósito y batería, y puede alternar entre los dos modos.
 *
 * <p>Implementa <strong>dos</strong> interfaces a la vez, algo que con la herencia de
 * clases no sería posible.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
// TODO (fase 2) Completa la declaración: hereda de una sola clase, pero
//   necesita DOS interfaces de este paquete, porque tiene depósito y batería.
public class CocheHibrido extends Coche implements Repostable, Electrico {

    /** Depósito de combustible del coche. */
    private final Deposito deposito;
    /** Batería de tracción del coche. */
    private final Bateria bateria;
    /** Cierto mientras el coche circula con el motor eléctrico. */
    private boolean modoElectrico;

    /**
     * Crea un coche híbrido en modo eléctrico, con el depósito vacío y la batería a cero.
     *
     * @param matricula matrícula en formato oficial español
     * @param velocidadMaxima velocidad máxima en kilómetros por hora
     * @param numeroPlazas plazas del vehículo
     * @param capacidadDeposito capacidad del depósito en litros
     * @param tipo combustible que admite
     * @param capacidadBateriaKwh capacidad de la batería en kilovatios hora
     * @throws MatriculaInvalidaException si la matrícula no cumple el formato
     */
    public CocheHibrido(String matricula, double velocidadMaxima, int numeroPlazas,
                        double capacidadDeposito, TipoCombustible tipo, double capacidadBateriaKwh)
            throws MatriculaInvalidaException {
        super(matricula, velocidadMaxima, numeroPlazas);
        this.deposito = new Deposito(capacidadDeposito, tipo);
        this.bateria = new Bateria(capacidadBateriaKwh, 0);
        this.modoElectrico = true;
    }

    /** Cambia entre el modo eléctrico y el de combustión. */
    public void alternarModo() {
        this.modoElectrico = !this.modoElectrico;
    }

    /**
     * Indica si el coche circula ahora mismo en modo eléctrico.
     *
     * @return {@code true} si está en modo eléctrico
     */
    public boolean isModoElectrico() {
        return modoElectrico;
    }

    @Override
    public void acelerar(double incremento) {
        super.acelerar(incremento);

        if (isModoElectrico()) {
            try {
                bateria.descargar(incremento);

            } catch (CargaInsuficienteException e) {
                alternarModo();
                deposito.consumir(incremento);
            }
        } else {
            deposito.consumir(incremento);
        }
    }

    @Override
    public String describir() {
        String modo = isModoElectrico() ? "modo eléctrico" : "modo térmico";

        return "Coche híbrido " + getMatricula() + ", " + getNumeroPlazas() + " plazas, "
                + deposito.getLitros() + "/" + deposito.getCapacidadLitros() + " l de "
                + deposito.getTipo().getDescripcion() + ", " + modo;
    }

    @Override
    public void repostar(double litros, TipoCombustible tipo) throws CombustibleIncompatibleException {
        deposito.llenar(litros, tipo);
    }

    /**
     * @deprecated Ahora es repostar(double, TipoCombustible)}
     */
    @Override
    @Deprecated
    public void repostar(double litros, char codigoCombustible) throws CombustibleIncompatibleException {
        repostar(litros, TipoCombustible.desdeCodigo(codigoCombustible));
    }

    @Override
    public double litrosDisponibles() {
        return deposito.getLitros();
    }

    @Override
    public double capacidadDeposito() {
        return deposito.getCapacidadLitros();
    }

    @Override
    public TipoCombustible getTipoCombustible() {
        return deposito.getTipo();
    }

    @Override
    public void cargarBateria(double kilovatiosHora) {
        bateria.cargar(kilovatiosHora);
    }

    @Override
    public double totalCargaBateria() {
        return bateria.getEstadoCargaKwh();
    }

    @Override
    public double porcentajeCarga() {
        return bateria.porcentaje();
    }
}
