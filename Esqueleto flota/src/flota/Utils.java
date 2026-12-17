package flota;

import java.util.*;

/**
 * Operaciones de consulta sobre listas de vehículos.
 *
 * <p>Clase de utilidades: es {@code final} y su constructor es privado, así que no se
 * puede heredar de ella ni crear objetos suyos. Todos sus métodos son estáticos.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
// TODO (fase 5) Es una clase de utilidades: nadie debe poder heredar de ella.
//   Le falta un modificador.
public final class Utils {

    /** Nadie crea objetos de esta clase. */
    private Utils() {
    }

    /**
     * Ordena la lista, en su sitio, por velocidad máxima (orden natural del vehículo).
     *
     * @param flota lista que se ordena; este método <strong>sí</strong> la modifica
     */
    public static void ordenarPorVelocidadMaxima(List<Vehiculo> flota) {
        if (flota != null) {
            Collections.sort(flota);
        }
    }

    /**
     * Devuelve un comparador de vehículos por kilómetros recorridos.
     *
     * @param ascendente {@code true} para ordenar de menos a más
     * @return el comparador pedido
     */
    public static Comparator<Vehiculo> porOdometro(final boolean ascendente) {
        return new Comparator<Vehiculo>() {
            @Override
            public int compare(Vehiculo v1, Vehiculo v2) {
                int resultado = Double.compare(v1.getOdometro(), v2.getOdometro());
                return ascendente ? resultado : -resultado;
            }
        };
    }

    /**
     * Devuelve las aeronaves que están en vuelo.
     *
     * @param flota lista de vehículos que se examina
     * @return las aeronaves volando, o una lista vacía si no hay ninguna
     */
    public static List<Aeronave> aeronavesEnVuelo(List<Vehiculo> flota) {
        List<Aeronave> resultado = new ArrayList<Aeronave>();

        if (flota == null) {
            return resultado;
        }

        for (Vehiculo v : flota) {
            if (v instanceof Aeronave) {
                Aeronave aeronave = (Aeronave) v;

                if (aeronave.estaVolando()) {
                    resultado.add(aeronave);
                }
            }
        }

        return resultado;
    }

    /**
     * Calcula la capacidad media de los depósitos de los vehículos que repostan.
     *
     * @param flota lista de vehículos que se examina
     * @return la media en litros, o {@code 0} si no hay ningún vehículo con depósito
     */
    public static double promedioCapacidadDepositos(List<Vehiculo> flota) {
        if (flota == null || flota.isEmpty()) {
            return 0.0;
        }

        double sumaCapacidad = 0.0;
        int contador = 0;

        for (Vehiculo v : flota) {
            if (v instanceof Repostable) {
                Repostable repostable = (Repostable) v;
                sumaCapacidad += repostable.capacidadDeposito();
                contador++;
            }
        }

        return contador == 0 ? 0.0 : sumaCapacidad / contador;
    }

    /**
     * Busca el vehículo con más kilómetros en el odómetro.
     *
     * @param flota lista de vehículos que se examina
     * @return el vehículo más rodado
     * @throws NoSuchElementException si la lista está vacía
     */
    public static Vehiculo vehiculoMasRodado(List<Vehiculo> flota) {
        if (flota == null || flota.isEmpty()) {
            throw new NoSuchElementException("La lista de vehículos está vacía o no existe.");
        }

        Vehiculo masRodado = flota.get(0);

        for (int i = 1; i < flota.size(); i++) {
            Vehiculo actual = flota.get(i);

            if (actual.getOdometro() > masRodado.getOdometro()) {
                masRodado = actual;
            }
        }

        return masRodado;
    }

    /**
     * Filtra los coches eléctricos cuya batería supera un porcentaje de carga.
     *
     * @param flota lista de vehículos que se examina
     * @param porcentaje porcentaje mínimo de carga, entre {@code 0} y {@code 100}
     * @return los coches eléctricos por encima de ese porcentaje
     */
    public static List<CocheElectrico> electricosConCargaSuperiorA(List<Vehiculo> flota, double porcentaje) {
        List<CocheElectrico> resultado = new ArrayList<CocheElectrico>();

        if (flota == null) {
            return resultado;
        }

        for (Vehiculo vehiculo : flota) {

            if (vehiculo instanceof CocheElectrico
                    && ((CocheElectrico) vehiculo).porcentajeCarga() > porcentaje) {
                resultado.add((CocheElectrico) vehiculo);
            }
        }

        return resultado;
    }

    /**
     * Convierte la posición de cada vehículo a coordenadas polares.
     *
     * @param flota lista de vehículos que se examina
     * @return una coordenada polar por vehículo, en el mismo orden
     */
    public static List<CoordenadaPolar> aPolares(List<Vehiculo> flota) {
        List<CoordenadaPolar> resultado = new ArrayList<CoordenadaPolar>();

        if (flota == null) {
            return resultado;
        }

        for (Vehiculo v : flota) {
            double x = v.getPosicionX();
            double y = v.getPosicionY();
            double radio = Math.hypot(x, y);
            double anguloGrados = Math.toDegrees(Math.atan2(y, x));
            resultado.add(new CoordenadaPolar(radio, anguloGrados));
        }

        return resultado;
    }

    /**
     * Comprueba si todos los vehículos superan una velocidad máxima dada.
     *
     * @param flota lista de vehículos que se examina
     * @param velocidadMinima velocidad de referencia en kilómetros por hora
     * @return {@code true} si todos la superan; con una lista vacía, {@code true}
     */
    public static boolean todosSuperan(List<Vehiculo> flota, double velocidadMinima) {
        if (flota == null || flota.isEmpty()) {
            return true;
        }

        for (Vehiculo v : flota) {
            if (v.getVelocidadMaxima() <= velocidadMinima) {
                return false;
            }
        }

        return true;
    }

    /**
     * Agrupa por tipo de combustible los vehículos que repostan.
     *
     * <p>Los coches eléctricos puros no aparecen en el resultado, porque no tienen
     * depósito.</p>
     *
     * @param flota lista de vehículos que se examina
     * @return un mapa de tipo de combustible a los vehículos que lo usan
     */
    public static Map<TipoCombustible, List<Vehiculo>> agruparPorCombustible(List<Vehiculo> flota) {
        Map<TipoCombustible, List<Vehiculo>> mapa = new EnumMap<TipoCombustible, List<Vehiculo>>(TipoCombustible.class);

        if (flota == null) {
            return mapa;
        }

        for (Vehiculo v : flota) {
            if (v instanceof Repostable) {
                Repostable repostable = (Repostable) v;
                TipoCombustible tipo = repostable.getTipoCombustible();
                List<Vehiculo> lista = mapa.get(tipo);

                if (lista == null) {
                    lista = new ArrayList<Vehiculo>();
                    mapa.put(tipo, lista);
                }

                lista.add(v);
            }
        }

        return mapa;
    }

    /**
     * Posición expresada en coordenadas polares.
     *
     * <p>Es una clase anidada <strong>estática</strong>: no necesita ningún objeto
     * {@code Utils} para existir.</p>
     */
    // TODO (fase 5) Esta clase anidada no necesita ningún objeto Utils para
    //   existir, y tampoco se debe heredar de ella. Le faltan DOS modificadores.
    public static final class CoordenadaPolar {

        /** Distancia al origen de coordenadas. */
        private final double radio;
        /** Ángulo respecto al eje X, en grados. */
        private final double anguloGrados;

        /**
         * Crea una coordenada polar.
         *
         * @param radio distancia al origen
         * @param anguloGrados ángulo en grados
         */
        public CoordenadaPolar(double radio, double anguloGrados) {
            this.radio = radio;
            this.anguloGrados = anguloGrados;
        }

        /**
         * Devuelve la distancia al origen.
         *
         * @return el radio
         */
        public double getRadio() {
            return radio;
        }

        /**
         * Devuelve el ángulo.
         *
         * @return el ángulo en grados
         */
        public double getAnguloGrados() {
            return anguloGrados;
        }

        @Override
        public String toString() {
            return String.format("(%.2f, %.1f grados)", radio, anguloGrados);
        }
    }
}
