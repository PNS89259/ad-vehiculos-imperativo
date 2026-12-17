package flota;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import flota.excepciones.CombustibleIncompatibleException;

/**
 * Programa de demostración de la flota.
 *
 * <p>Recorre los diez pasos que pide la fase 7 del enunciado.</p>
 *
 * @author Departamento de Informática
 * @version 1.0
 */
public class Principal {

    /**
     * Datos de ejemplo: una cadena por vehículo, con los campos separados por
     * punto y coma. Las dos últimas están mal a propósito y la flota tiene que
     * descartarlas sin dejar de construir las demás.
     *
     * <p>El primer campo dice el tipo. Los siguientes son, para todos, la
     * matrícula y la velocidad máxima; a partir de ahí, cada tipo tiene los
     * suyos, tal y como describe la fase 4 del enunciado.</p>
     */
    private static final String[] DATOS = {
        "COCHE_COMBUSTIBLE;1234BCD;180;5;55;G",
        "COCHE_COMBUSTIBLE;2468FGH;165;5;60;D",
        "COCHE_ELECTRICO;5678JKL;160;5;58",
        "COCHE_ELECTRICO;1357MNP;150;4;40",
        "COCHE_HIBRIDO;9012RST;175;5;45;G;13",
        "COCHE_HIBRIDO;3690VWX;170;5;40;G;9",
        "AERONAVE;3344YZB;320;4;Avioneta escuela;190;Q",
        "AERONAVE;7788CDF;410;6;Taxi aereo;340;Q",
        "",
        "COCHE_COMBUSTIBLE;AAAA111;180;5;55;G",
        "COCHE_ELECTRICO;4455GHJ;ciento sesenta;5;58",
    };

    /** Esta clase solo sirve para arrancar el programa: no se crean objetos suyos. */
    private Principal() {
    }

    /**
     * Punto de entrada del programa.
     *
     * @param argumentos no se utilizan
     */
    public static void main(String[] argumentos) {

        // 7.1. Crear Flota, ya estaba hecho
        System.out.println("7.1. Construcción de la flota");
        Flota flota = Flota.crearDesde(DATOS);
        System.out.println("Flota creada: " + flota.tamano() + " vehículos");

        // 7.2. Imprima cuántos vehículos hay y el valor de Vehiculo.getTotalVehiculos()
        System.out.println("\n7.2. Imprima cuántos vehículos hay y el valor de Vehiculo.getTotalVehiculos()");
        System.out.println("Vehículos en la flota: " + flota.tamano());
        System.out.println("Total de vehículos instanciados: " + Vehiculo.getTotalVehiculos());
        /*
         * <p>getTotalVehiculos() es un contador que se incrementa en el constructor de
         * Vehículo cada vez que se instancia uno.
         * flota.tamano() es la cantidad de elementos almacenados en la lista de la flota.
         * </p>
         */

        // 7.3. Ordene la flota por velocidad máxima y la liste.
        System.out.println("\n7.3. Ordene la flota por velocidad máxima y la liste.");
        List<Vehiculo> lista = new ArrayList<Vehiculo>(flota.getVehiculos());
        Utils.ordenarPorVelocidadMaxima(lista);

        for (Vehiculo v : lista) {
            System.out.println(v);
        }

        // 7.4. La vuelva a ordenar con Utils.porOdometro(false) y la liste.
        System.out.println("\n7.4. La vuelva a ordenar con Utils.porOdometro(false) y la liste.");
        Collections.sort(lista, Utils.porOdometro(false));

        for (Vehiculo v : lista) {
            System.out.println(v);
        }

        // 7.5. Reposte un coche de combustible y provoque a propósito una CombustibleIncompatibleException capturada y explicada por pantalla.
        System.out.println("\n7.5. Reposte un coche de combustible y provoque a propósito una CombustibleIncompatibleException capturada y explicada por pantalla.");

        for (Vehiculo v : flota) {
            if (v instanceof CocheCombustible) {
                CocheCombustible coche = (CocheCombustible) v;

                try {
                    System.out.println("Repostando DIESEL en el coche" + coche.getMatricula() + " de GASOLINA.");
                    coche.repostar(10.0, TipoCombustible.GASOLEO);

                } catch (CombustibleIncompatibleException e) {
                    System.out.println("Excepción capturada: " + e.getMessage());
                }

                break;
            }
        }

        // 7.6. Cargue un coche eléctrico y muestre su porcentaje de carga antes y después.
        System.out.println("\n7.6. Cargue un coche eléctrico y muestre su porcentaje de carga antes y después.");
        for (Vehiculo v : flota) {
            if (v instanceof CocheElectrico) {
                CocheElectrico cocheElec = (CocheElectrico) v;
                System.out.println("Coche " + cocheElec.getMatricula() + " con " + cocheElec.porcentajeCarga() + "% de carga.");
                cocheElec.cargarBateria(15.0);
                System.out.println("Ahora tiene " + cocheElec.porcentajeCarga() + "% de carga.");
                break;
            }
        }

        // 7.7. Haga despegar una aeronave, la haga ganar altura, intente repostarla en vuelo (excepción capturada), la haga aterrizar y la reposte ya en tierra.
        System.out.println("\n7.7. Haga despegar una aeronave, la haga ganar altura, intente repostarla en vuelo (excepción capturada), la haga aterrizar y la reposte ya en tierra.");
        for (Vehiculo v : flota) {

            if (v instanceof Aeronave) {
                Aeronave aeronave = (Aeronave) v;
                aeronave.despegar();
                aeronave.ganarAltura(2500);

                try {
                    System.out.println("Intentando repostar la aeronave en vuelo.");
                    aeronave.repostar(40.0, TipoCombustible.QUEROSENO);

                } catch (CombustibleIncompatibleException e) {
                    System.out.println("Error de combustible: " + e.getMessage());

                } catch (RuntimeException e) {
                    System.out.println("Excepción capturada: " + e.getMessage());
                }

                aeronave.aterrizar();
                System.out.println("Aeronave en tierra. Va repostar.");

                try {
                    aeronave.repostar(40.0, TipoCombustible.QUEROSENO);
                    System.out.println("Repostaje completado con éxito.");

                } catch (CombustibleIncompatibleException e) {
                    System.out.println("Error al repostar en tierra: " + e.getMessage());
                }

                break;
            }
        }

        // 7.8. Imprima el resultado de aeronavesEnVuelo, promedioCapacidadDepositos, vehiculoMasRodado, electricosConCargaSuperiorA(flota, 50), todosSuperan(flota, Vehiculo.VELOCIDAD_MINIMA_AUTOPISTA) y agruparPorCombustible.
        System.out.println("\n7.8. Imprima el resultado de aeronavesEnVuelo, promedioCapacidadDepositos, vehiculoMasRodado, electricosConCargaSuperiorA(flota, 50), todosSuperan(flota, Vehiculo.VELOCIDAD_MINIMA_AUTOPISTA) y agruparPorCombustible.");
        System.out.println("Aeronaves en vuelo: " + Utils.aeronavesEnVuelo(lista));
        System.out.println("Promedio de capacidad de depósitos: " + Utils.promedioCapacidadDepositos(lista) + " L");
        System.out.println("Vehículo más rodado: " + Utils.vehiculoMasRodado(lista));
        System.out.println("Eléctricos con carga mayor de 50%: " + Utils.electricosConCargaSuperiorA(lista, 50.0));
        System.out.println("¿Todos superan la velocidad mínima de autopista?: "
                + Utils.todosSuperan(lista, Vehiculo.VELOCIDAD_MINIMA_AUTOPISTA));

        System.out.println("\nAgrupar vehículos por combustible:");
        Map<TipoCombustible, List<Vehiculo>> mapa = Utils.agruparPorCombustible(lista);

        for (Map.Entry<TipoCombustible, List<Vehiculo>> entrada : mapa.entrySet()) {
            System.out.println(entrada.getKey() + " hay: " + entrada.getValue().size());
        }

        // 7.9. Recorra flota.losQueCumplen(criterio) con los dos criterios anónimos de la fase 6.
        System.out.println("\n7.9. Recorra flota.losQueCumplen(criterio) con los dos criterios anónimos de la fase 6.");
        System.out.println("\nVehículos con velocidad máxima mayor que 170 km/h");
        for (Vehiculo v : flota.losQueCumplen(new Criterio() {
            @Override
            public boolean cumple(Vehiculo vehiculo) {
                return vehiculo.getVelocidadMaxima() > 170.0;
            }
        })) {
            System.out.println(v);
        }

        System.out.println("\nVehículos en la mitad norte del plano (Y > 0)");
        for (Vehiculo v : flota.losQueCumplen(new Criterio() {
            @Override
            public boolean cumple(Vehiculo vehiculo) {
                return vehiculo.getPosicionY() > 0;
            }
        })) {
            System.out.println(v);
        }

        // 7.10. Convierta las posiciones a polares y las liste.
        System.out.println("\n7.10. Convierta las posiciones a polares y las liste.");

        List<Utils.CoordenadaPolar> polares = Utils.aPolares(lista);

        for (int i = 0; i < lista.size(); i++) {
            System.out.println(lista.get(i).getMatricula() + " es " + polares.get(i));
        }
        // No hemos desplazado ningún vehículo, así que es normal que tengamos todo ceros.

    }
}
