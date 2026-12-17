package flota;

import java.util.*;

import flota.excepciones.MatriculaInvalidaException;

/**
 * Conjunto de vehículos con el que trabaja el programa.
 *
 * <p>La flota <strong>contiene</strong> una lista de vehículos: no hereda de
 * {@code ArrayList}. Al implementar {@link Iterable} se puede recorrer con un
 * {@code for-each} sin dar acceso a la lista de dentro.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
// TODO (fase 2) Completa la declaración: la flota NO hereda de ArrayList,
//   pero debe poder recorrerse con un for-each. ¿Qué interfaz del JDK falta,
//   y con qué tipo entre los ángulos?
public class Flota implements Iterable<Vehiculo> {

    /**
     * Nombre de la flota.
     */
    private final String nombre;
    /**
     * Vehículos que componen la flota.
     */
    private final List<Vehiculo> vehiculos = new ArrayList<Vehiculo>();

    /**
     * Crea una flota vacía.
     *
     * @param nombre nombre de la flota
     */
    public Flota(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Añade un vehículo a la flota.
     *
     * @param vehiculo vehículo que se incorpora, no nulo
     */
    public void anadir(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("No puede ser valor nulo.");
        }

        vehiculos.add(vehiculo);
    }

    /**
     * Devuelve cuántos vehículos hay en la flota.
     *
     * @return el número de vehículos
     */
    public int tamano() {
        return vehiculos.size();
    }

    /**
     * Devuelve el nombre de la flota.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve una vista no modificable de los vehículos.
     *
     * @return la lista de vehículos, que no admite cambios
     */
    public List<Vehiculo> getVehiculos() {
        return Collections.unmodifiableList(vehiculos);
    }

    @Override
    public Iterator<Vehiculo> iterator() {
        return vehiculos.iterator();
    }

    /**
     * Devuelve un recorrido que solo entrega los vehículos que cumplen un criterio.
     *
     * @param criterio condición que deben cumplir
     * @return un {@link Iterable} que se puede usar en un {@code for-each}
     */
    // TODO (fase 6) Al parámetro le falta un modificador: sin él, la clase
    //   anónima de dentro no puede usarlo (Java 7).
    public Iterable<Vehiculo> losQueCumplen(final Criterio criterio) {
        return new Iterable<Vehiculo>() {
            @Override
            public Iterator<Vehiculo> iterator() {
                return new RecorridoFiltrado(criterio);
            }
        };
    }

    /**
     * Elimina de la flota los vehículos sin matrícula utilizable, recorriendo la
     * colección con un iterador explícito.
     */
    public void purgarSinMatricula() {
        Iterator<Vehiculo> it = vehiculos.iterator();
        while (it.hasNext()) {
            Vehiculo v = it.next();
            if (v.getMatricula() == null || v.getMatricula().trim().isEmpty()) {
                it.remove();
            }
        }
    }

    private class RecorridoFiltrado implements Iterator<Vehiculo> {

        private final Criterio criterio;
        private int indice = 0;
        private Vehiculo siguiente = null;

        public RecorridoFiltrado(Criterio criterio) {
            this.criterio = criterio;
            avanzar();
        }

        private void avanzar() {
            siguiente = null;
            while (indice < vehiculos.size()) {
                Vehiculo v = vehiculos.get(indice++);

                if (criterio == null || criterio.cumple(v)) {
                    siguiente = v;
                    break;
                }
            }
        }

        @Override
        public boolean hasNext() {
            return siguiente != null;
        }

        @Override
        public Vehiculo next() {
            if (siguiente == null) {
                throw new NoSuchElementException("No hay más vehículos que cumplan el criterio.");
            }

            Vehiculo actual = siguiente;
            avanzar();
            return actual;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("No se permite eliminar elementos mediante este iterador filtrado.");
        }
    }

    /**
     * Construye una flota a partir de un conjunto de datos en memoria.
     *
     * <p>Cada cadena describe un vehículo, con los campos separados por punto y coma.
     * Las cadenas vacías se ignoran y las que tienen un formato incorrecto se descartan
     * avisando por pantalla, sin interrumpir la construcción del resto.</p>
     *
     * <p>getTotalVehiculos() es un contador que se incrementa en el constructor de
     * Vehículo cada vez que se instancia uno.
     * flota.tamano() es la cantidad de elementos almacenados en la lista de la flota.
     * </p>
     *
     * @param lineasDatos datos de los vehículos, uno por cadena
     * @return la flota construida, sin los datos con formato incorrecto
     */
    public static Flota crearDesde(String[] lineasDatos) {
        Flota flota = new Flota("Flota");

        if (lineasDatos == null) {
            return flota;
        }

        int descartados = 0;

        for (int i = 0; i < lineasDatos.length; i++) {
            String linea = lineasDatos[i];

            if (linea == null || linea.trim().isEmpty()) {
                continue;
            }

            try {
                String[] campos = linea.split(";");
                Vehiculo vehiculo = construir(campos);
                flota.vehiculos.add(vehiculo);

            } catch (MatriculaInvalidaException | IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                descartados++;
                System.out.println("Error en el dato de posición [" + i + "], motivo: " + e.getMessage());
            }
        }

        System.out.println("Proceso de construcción finalizado. Vehículos descartados: " + descartados);
        return flota;
    }

    private static Vehiculo construir(String[] campos) throws MatriculaInvalidaException {
        if (campos == null || campos.length < 3) {
            throw new IllegalArgumentException("Campos insuficientes para construir un vehículo.");
        }

        String tipo = campos[0].trim();
        String matricula = campos[1].trim();
        double velocidadMaxima = Double.parseDouble(campos[2].trim());

        switch (tipo) {
            case "COCHE_COMBUSTIBLE": {
                int plazas = Integer.parseInt(campos[3].trim());
                double capacidadDeposito = Double.parseDouble(campos[4].trim());
                char codigoCombustible = campos[5].trim().charAt(0);
                TipoCombustible tipoCombustible = TipoCombustible.desdeCodigo(codigoCombustible);
                return new CocheCombustible(matricula, velocidadMaxima, plazas, capacidadDeposito, tipoCombustible);
            }
            case "COCHE_ELECTRICO": {
                int plazas = Integer.parseInt(campos[3].trim());
                double capacidadBateriaKwh = Double.parseDouble(campos[4].trim());
                return new CocheElectrico(matricula, velocidadMaxima, plazas, capacidadBateriaKwh);
            }
            case "COCHE_HIBRIDO": {
                int plazas = Integer.parseInt(campos[3].trim());
                double capacidadDeposito = Double.parseDouble(campos[4].trim());
                char codigoCombustible = campos[5].trim().charAt(0);
                TipoCombustible tipoCombustible = TipoCombustible.desdeCodigo(codigoCombustible);
                double capacidadBateriaKwh = Double.parseDouble(campos[6].trim());
                return new CocheHibrido(matricula, velocidadMaxima, plazas, capacidadDeposito, tipoCombustible, capacidadBateriaKwh);
            }
            case "AERONAVE": {
                int pasajeros = Integer.parseInt(campos[3].trim());
                String nombre = campos[4].trim();
                double capacidadDeposito = Double.parseDouble(campos[5].trim());
                char codigoCombustible = campos[6].trim().charAt(0);
                TipoCombustible tipoCombustible = TipoCombustible.desdeCodigo(codigoCombustible);
                return new Aeronave(matricula, velocidadMaxima, pasajeros, nombre, capacidadDeposito, tipoCombustible);
            }
            default:
                throw new IllegalArgumentException("No existe el tipo introducido: " + tipo);
        }
    }
}
