# Flota de Vehículos
## Fase 1

### ¿Por qué Vehiculo y Coche pueden y deben ser abstractas y las demás no?
Son clases muy genéricas. Un vehículo ya lo vemos en el mismo esquema que puede ser tanto un Coche como una Aeronave, eso sin pensar en más cosas del futuro. Ahora un Coche le podemos aplicar la misma lógica, ya que este puede ser un turismo, deportivo...

### ¿Por qué Deposito y Bateria son clases aparte y no campos sueltos dentro de cada vehículo? ¿Qué relación las une a sus vehículos: «es un» o «tiene un»?
Ambas clases tienen atributos propios que van a ir juntos en sus respectivas clases sin tener que repetirse cada atributo en cada nueva clase que lo necesite.

El **«es un»** es una relación donde una clase hereda de otra. Y el **«tiene un»** es una relación de referencia donde una clase necesita de otra.


### ¿Por qué CocheHibrido puede implementar Repostable y Electrico a la vez, y en cambio no podría heredar de dos clases?
En JAVA nunca se puede heredad de dos clases, eso como norma estricta. Ahora, una clase si puede implementar las Interfaces que necesite para adquirir comportamientos que la clase va necesitar.


### ¿Qué campos suben a Vehiculo, cuáles bajan a las subclases y con qué criterio se decide?
Suben a Vehiculo los atributos que deben de ser comunes a todos los vehículos. Y bajar a las subclases serían todos los atributos específicos que son propios de ellas.



### ¿Por qué Flota contiene una lista de vehículos en vez de heredar de ArrayList<Vehiculo>? Nombra dos métodos que heredaría y que no deberían estar en su interfaz pública.
Porque se declara como la Interfaz List y se instancia como la clase ArrayList, de ésta manera no se pueden usar métodos internos. Métodos que heredarían en el supuesto caso:
- clear()
- remove()

## Fase 2
### Tarea 2.1 — Escribe las ocho declaraciones de clase
| Fichero | Qué falta en su declaración | Qué pongo yo |
|---|---|---|
| `Vehiculo` | si la clase se puede instanciar y qué interfaz del JDK la hace ordenable | Comparable |
| `Coche` | si se puede instanciar, de quién hereda y qué interfaz ofrece | implements |
| `CocheCombustible` | de quién hereda y qué interfaz ofrece | implements |
| `CocheElectrico` | de quién hereda y qué interfaz ofrece | implements |
| `CocheHibrido` | de quién hereda y **qué dos** interfaces ofrece | implements |
| `Aeronave` | de quién hereda y **qué tres** interfaces ofrece | implements |
| `Flota` | qué interfaz del JDK la hace recorrible con `for-each`, y con qué tipo genérico | Iterable de Vehículos |
| `Utils` | el modificador que impide heredar de ella, y los dos que necesita `CoordenadaPolar` | final para impedir herencia |

Modificaciones:
```java
1. public abstract class Vehiculo implements Comparable<Vehiculo> {
2. public abstract class Coche extends Vehiculo implements Acelerable {
3. public class CocheCombustible extends Coche implements Repostable {
4. public class CocheElectrico extends Coche implements Electrico {
5. public class CocheHibrido extends Coche implements Repostable, Electrico {
6. public class Aeronave extends Vehiculo implements Acelerable, Volable, Repostable {
7. public class Flota implements Iterable<Vehiculo> {
8. public final class Utils {
```

### Tarea 2.2 — Añade los seis modificadores que faltan
| Dónde | Pista | Qué pongo yo |
|---|---|---|
| `Vehiculo.VELOCIDAD_MINIMA_AUTOPISTA` | es una constante compartida por todos los vehículos | final por ser constante |
| `Vehiculo.matricula` | se asigna una vez y no debe cambiar jamás | final por ser constante |
| `Vehiculo.getMatricula()` | ninguna subclase debe poder sobrescribirlo | final pora no sobrescribirse |
| `Utils` | nadie debe poder heredar de una clase de utilidades | final para no heredarse (ya puesto) |
| `Utils.CoordenadaPolar` | no necesita ningún objeto `Utils` para existir, y tampoco se hereda (faltan **dos**) | static al no necesitar objetos y final para que no se herede |
| el parámetro de `Flota.losQueCumplen(...)` | sin él, la clase anónima de dentro no puede usarlo (Java 7) | final a la variable para que no cambie la referencia tras recibirse |

Modificaciones:
```java
1. public static final double VELOCIDAD_MINIMA_AUTOPISTA = 60.0;
2. private final String matricula;
3. public final String getMatricula() {return matricula;}
4. // Punto 8 del apartado anterior
5. public static final class CoordenadaPolar {
6. public Iterable<Vehiculo> losQueCumplen(final Criterio criterio) {
```

### Tarea 2.3 — Lee `TipoCombustible` y contesta dos preguntas
1. Ábrelo y localiza el constructor y el método `public static TipoCombustible desdeCodigo(char codigo)`.
```java
public static TipoCombustible desdeCodigo(char codigo) {
        for (TipoCombustible tipo : values()) {
            if (tipo.codigo == codigo) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Código de combustible desconocido: " + codigo);
    }
```

 #### **(a)** qué defecto del apartado 1.1 arregla este enumerado y qué error concreto deja de ser posible al usarlo en vez de un `char`; 
 Al ser TipoCombustible en lugar de char sólo se podrán usar los valores declarados en el enum, que son G, D y Q.
 
 #### **(b)** por qué `desdeCodigo` lanza `IllegalArgumentException` y no una excepción comprobada. **[Teoría: tipos enumerados, miembros `static`, excepción no comprobada]**
 Hereda de RunTimeException, por lo tanto será una excepción no comprobada que implementándola en el método ahorrará tiempo y líneas de código validando el dato de entrada (char codigo) en lugar de andar capturándolo cada vez que se llame el método.

 ### Tarea 2.4 — Escribe los siete métodos de `Vehiculo`
 #### protected Vehiculo(String matricula, double velocidadMaxima)
 ```java
 protected Vehiculo(String matricula, double velocidadMaxima) throws MatriculaInvalidaException {
    if (matricula == null || matricula.isEmpty() || !PATRON_MATRICULA.matcher(matricula).matches()) {
        throw new MatriculaInvalidaException("Matrícula no válida: " + matricula);
    }
    this.matricula = matricula;
    this.velocidadMaxima = velocidadMaxima;
}
 ```

 #### public void mover(double metrosX, double metrosY)
 ```java
 public void mover(double metrosX, double metrosY) {
    this.posicionX += metrosX;
    this.posicionY += metrosY;
    double distancia = Math.sqrt(Math.pow(metrosX, 2) + Math.pow(metrosY, 2));
    this.odometro += distancia;
}
 ```

 #### protected void fijarVelocidad(double nuevaVelocidad)
 ```java
 protected void fijarVelocidad(double nuevaVelocidad) {
    if (nuevaVelocidad < 0 || nuevaVelocidad > velocidadMaxima) {
        throw new VelocidadNoPermitidaException("Velocidad no permitida: " + nuevaVelocidad);
    }
    this.velocidad = nuevaVelocidad;
}
 ```

 #### @Override public String toString()
 ```java
 @Override
public String toString() {
    return  describir();
}
 ```

 #### @Override public boolean equals(Object otro)
 ```java
 @Override
    public boolean equals(Object otro) {
        if (this == otro) return true;
        if (otro == null || getClass() != otro.getClass()) return false;
        Vehiculo vehiculo = (Vehiculo) otro;
        return this.matricula.equals(vehiculo.matricula);
    }
 ```

 #### @Override public int hashCode()
 ```java
 public int hashCode() {
    return this.matricula.hashCode();
}
 ```

 #### @Override public int compareTo(Vehiculo otro)
 ```java
 @Override
public int compareTo(Vehiculo otro) {
    return Double.compare(this.velocidad, otro.getVelocidad());
}
 ```

 #### ¿Por qué restar dos double es mala idea en un compareTo?
 El problema de restar dos double viene por la pérdida de precisión del redondeo flotante.

### Tarea 2.5 — Escribe los cuatro `describir()`
#### `CocheCombustible`
```java
@Override
public String describir() {
    return "Coche de combustión " + getMatricula() + ", " + getNumeroPlazas() + " plazas, "
            + deposito.getLitros() + "/" + deposito.getCapacidadLitros() + " l de "
            + deposito.getTipo().getDescripcion();
}
```

#### `CocheElectrico`
```java
@Override
public String describir() {
    return "Coche eléctrico " + getMatricula() + ", " + getNumeroPlazas() + " plazas, batería al "
                + (int) bateria.porcentaje() + " %";
}
```

#### `CocheHibrido`
```java
@Override
public String describir() {
    String modo = isModoElectrico() ? "modo eléctrico" : "modo térmico";

    return "Coche híbrido " + getMatricula() + ", " + getNumeroPlazas() + " plazas, "
            + deposito.getLitros() + "/" + deposito.getCapacidadLitros() + " l de "
            + deposito.getTipo().getDescripcion() + ", " + modo;
}
```

#### `Aeronave`
```java
@Override
public String describir() {
    String estado = estaVolando() ? ("volando a " + getAlturaVuelo() + " m") : "en tierra";

    return "Aeronave " + getNombre() + " (" + getMatricula() + "), "
            + getCapacidadPasajeros() + " pasajeros, " + estado;
}
```

### Tarea 2.6 — Escribe los cuatro métodos de `Deposito` y `Bateria`
#### Deposito.llenar(double litrosAnadidos, TipoCombustible tipoAnadido)
```java
public double llenar(double litrosAnadidos, TipoCombustible tipoAnadido)
        throws CombustibleIncompatibleException {
    if (litrosAnadidos < 0) {
        throw new IllegalArgumentException("La cantidad a añadir no puede ser negativa: " + litrosAnadidos);
    }
    if (tipoAnadido != this.tipo) {
        throw new CombustibleIncompatibleException(this.tipo, tipoAnadido);
    }
    double espacioDisponible = this.capacidadLitros - this.litros;
    if (litrosAnadidos > espacioDisponible) {
        double sobrante = litrosAnadidos - espacioDisponible;
        this.litros = this.capacidadLitros;
        return sobrante;
    } else {
        this.litros += litrosAnadidos;
        return 0.0;
    }
}
```

#### Deposito.consumir(double litrosPedidos)
```java
public double consumir(double litrosPedidos) {
    if (litrosPedidos < 0) {
        throw new IllegalArgumentException("La cantidad pedida no puede ser negativa: " + litrosPedidos);
    }
    double litrosServidos;
    if (litrosPedidos > this.litros) {
        litrosServidos = this.litros;
        this.litros = 0.0;
    } else {
        litrosServidos = litrosPedidos;
        this.litros -= litrosPedidos;
    }
    return litrosServidos;
}
```

#### Bateria.cargar(double kilovatiosHora)
```java
public void cargar(double kilovatiosHora) {
    if (kilovatiosHora < 0) {
        throw new IllegalArgumentException("La energía a cargar no puede ser negativa: " + kilovatiosHora);
    }
    this.estadoCargaKwh += kilovatiosHora;
    if (this.estadoCargaKwh > this.capacidadMaximaKwh) {
        this.estadoCargaKwh = this.capacidadMaximaKwh;
    }
}
```

#### Bateria.descargar(double kilovatiosHora)
```java
public double descargar(double kilovatiosHora) throws CargaInsuficienteException {
    if (kilovatiosHora < 0) {
        throw new IllegalArgumentException("La energía solicitada no puede ser negativa: " + kilovatiosHora);
    }
    if (kilovatiosHora > this.estadoCargaKwh) {
        throw new CargaInsuficienteException("Carga insuficiente. Solicitado: "
                + kilovatiosHora + " kWh, disponible: " + this.estadoCargaKwh + " kWh");
    }
    this.estadoCargaKwh -= kilovatiosHora;
    return kilovatiosHora;
}
```

### Tarea 2.7 — Comprueba antes de entregar
>**Anotación**: En IntelliJ se saca la consola con `Alt + F12`, luego debemos asegurarnos de estar en la ruta correcta para lanzar el comando de compilado.

```powershell
PS C:\Users\Hugo\Documents\workspaces\acceso-datos\flota-vehiculos\Esqueleto flota> javac --release 8 -encoding UTF-8 -d out -sourcepath src src/flota/*.java src/flota/excepciones/*.java

warning: [options] source value 8 is obsolete and will be removed in a future release
warning: [options] target value 8 is obsolete and will be removed in a future release
warning: [options] To suppress warnings about obsolete options, use -Xlint:-options.
3 warnings
```

## Fase 3 — Las interfaces
### `Coche.acelerar`
```java
@Override
public void acelerar(double incremento) {
    if (incremento < 0) {
        throw new IllegalArgumentException("El incremento no puede ser negativo: " + incremento);
    }
    fijarVelocidad(getVelocidad() + incremento);
}
```

### `Coche.frenar`
```java
@Override
public void frenar(double decremento) {
    if (decremento < 0) {
        throw new IllegalArgumentException("El decremento no puede ser negativo: " + decremento);
    }
    fijarVelocidad(getVelocidad() - decremento);
}
```

### `Coche.detener`
```java
@Override
public void detener() {
    fijarVelocidad(0);
}
```

### `CocheCombustible.repostar`
```java
@Override
public void repostar(double litros, TipoCombustible tipo) throws CombustibleIncompatibleException {
    deposito.llenar(litros, tipo);
}
```

```java
/**
 * @deprecated El disponible es repostar(double, TipoCombustible)}
 */
@Override
@Deprecated
public void repostar(double litros, char codigoCombustible) throws CombustibleIncompatibleException {
    repostar(litros, TipoCombustible.desdeCodigo(codigoCombustible));
}
```

### `CocheElectrico.cargarBateria`
```java
@Override
public void cargarBateria(double kilovatiosHora) {
    bateria.cargar(kilovatiosHora);
}
```

### `CocheHibrido.alternarModo`
```java
public void alternarModo() {
    this.modoElectrico = !this.modoElectrico;
}
```

### `CocheHibrido.acelerar`
```java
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
```

### `CocheHibrido.repostar`
```java
@Override
public void repostar(double litros, TipoCombustible tipo) throws CombustibleIncompatibleException {
    deposito.llenar(litros, tipo);
}
```

### `CocheHibrido.repostar`
```java
/**
 * @deprecated Ahora es repostar(double, TipoCombustible)}
 */
@Override
@Deprecated
public void repostar(double litros, char codigoCombustible) throws CombustibleIncompatibleException {
    repostar(litros, TipoCombustible.desdeCodigo(codigoCombustible));
}
```

### `CocheHibrido.cargarBateria`
```java
@Override
public void cargarBateria(double kilovatiosHora) {
    bateria.cargar(kilovatiosHora);
}
```

### `Aeronave.acelerar`
```java
    @Override
    public void acelerar(double incremento) {
        if (incremento <= 0) {
            throw new IllegalArgumentException("El incremento no puede ser negativo: "+ incremento);
        }

        fijarVelocidad(getVelocidad() + incremento);
    }
```

### `Aeronave.frenar`
```java
@Override
public void frenar(double decremento) {
    if (decremento <= 0) {
        throw new IllegalArgumentException("El decremento no puede ser negativo: " + decremento);
    }
    fijarVelocidad(getVelocidad() - decremento);
}
```

### `Aeronave.detener`
```java
    @Override
    public void detener() {
        fijarVelocidad(0);
    }
```

### `Aeronave.despegar`
```java
public void despegar() {
    if (volando) {
        throw new ManiobraNoPermitidaException("La aeronave ya está volando.");
    }
    this.volando = true;
    this.alturaVuelo = Volable.ALTURA_MINIMA_CRUCERO;
}
```

### `Aeronave.despegar`
```java
@Override
public void aterrizar() {
    if (!volando) {
        throw new ManiobraNoPermitidaException("La aeronave está en tierra.");
    }
    this.volando = false;
    this.alturaVuelo = 0;
}
```

### `Aeronave.ganarAltura`
```java
@Override
public void ganarAltura(int metros) {
    if (!volando) {
        throw new ManiobraNoPermitidaException("No puede ganar altura si no está volando.");
    }
    if (metros < 0) {
        throw new IllegalArgumentException("Metros no puede ser negativo: " + metros);
    }
    this.alturaVuelo += metros;
}
```

### `Aeronave.perderAltura`
```java
@Override
public void perderAltura(int metros) {
    if (!volando) {
        throw new ManiobraNoPermitidaException("No puede ganar altura si no está volando.");
    }
    if (metros < 0) {
        throw new IllegalArgumentException("Metros no puede ser negativo: " + metros);
    }
    if (this.alturaVuelo - metros < Volable.ALTURA_MINIMA_CRUCERO) {
        throw new ManiobraNoPermitidaException("No puedes descender de " + Volable.ALTURA_MINIMA_CRUCERO + " en pleno vuelo");
    }
    this.alturaVuelo -= metros;
}
```

### `Aeronave.repostar`
```java
@Override
public void repostar(double litros, TipoCombustible tipo) throws CombustibleIncompatibleException {
    if (volando) {
        throw new ManiobraNoPermitidaException("No se puede repostar mientras se está volando");
    }
}
```

```java
/**
 * @deprecated Usar repostar(double litros, TipoCombustible tipo)
 */
@Override
@Deprecated
public void repostar(double litros, char codigoCombustible) throws CombustibleIncompatibleException {
    repostar(litros, TipoCombustible.desdeCodigo(codigoCombustible));
}
```

## Fase 4 — Excepciones y construcción de la flota
### 4.1 Justificación de las excepciones propias
`MatriculaInvalidaException`, `CombustibleIncompatibleException` y `CargaInsuficienteException` son comprobadas y heredan de `Exception`, por lo que son previsibles las podemos gestionar con `try-catch` o reanalizarlas con `throws`.

`ManiobraNoPermitidaException` y `VelocidadNoPermitidaException` son no comprobadas, heredan de `IllegalArgumentException` que a su vez hereda de `RuntimeException`, por lo que no requieren captura obligatoria y debemos ser nosotros mismos quienes las indiquemos en cada caso.

El constructor que recibe una causa nos permite trabajar una excepción de específica dentro de una excepción más general pudiendo extender el diagnóstico de errores cuando salga por consola.

### 4.2 Construir la flota a partir de los datos de partida
```java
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
```
#### 4.2.2 `NumberFormatException` no puede ir en esa lista, decir por qué.
No puede incluirse en la lista del multi-catch porque es una clase hija de `IllegalArgumentException` que ya revisamos, y Java no permite capturar haciendo redundancia.

#### 4.2.3 Capturar o declarar, propagación
Es mejorar declarar con `throws` en lugar de capturar para mantener el Principio de Responsabilidad Única, en este caso `construir` solo debe hacer la única acción de devolver un vehículo, y `crearDesde` el resto de acciones.

#### 4.2.5 Diferencia entre `Vehiculo.getTotalVehiculos()` y `flota.tamano()`
`Vehiculo.getTotalVehiculos()` es un contador que se incrementa en el constructor de
Vehículo cada vez que se instancia uno.
`flota.tamano()` es la cantidad de elementos almacenados en la lista de la flota.

## Fase 5 — Colecciones y la clase `Utils`
###  pareja final + constructor privado
Con `final` se impide que pueda ser heredada, mientras que definir un constructor `private` evita la creación de instancias con `new Utils()`.

### `static void ordenarPorVelocidadMaxima(List<Vehiculo> flota)`
```java
public static void ordenarPorVelocidadMaxima(List<Vehiculo> flota) {
    if (flota != null) {
        Collections.sort(flota);
    }
}
```

### `static Comparator<Vehiculo> porOdometro(final boolean ascendente)`
```java
public static Comparator<Vehiculo> porOdometro(final boolean ascendente) {
    return new Comparator<Vehiculo>() {
        @Override
        public int compare(Vehiculo v1, Vehiculo v2) {
            int resultado = Double.compare(v1.getOdometro(), v2.getOdometro());
            return ascendente ? resultado : -resultado;
        }
    };
}
```

### `static List<Aeronave> aeronavesEnVuelo(List<Vehiculo> flota)`
```java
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
```

### `static double promedioCapacidadDepositos(List<Vehiculo> flota)`
```java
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
```

### `static Vehiculo vehiculoMasRodado(List<Vehiculo> flota)`
```java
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
```

### `static List<CocheElectrico> electricosConCargaSuperiorA(List<Vehiculo> flota, double porcentaje)`
```java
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
```

### `static List<CoordenadaPolar> aPolares(List<Vehiculo> flota)`
```java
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
```

### `static boolean todosSuperan(List<Vehiculo> flota, double velocidadMinima)`
```java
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
```

### `static Map<TipoCombustible, List<Vehiculo>> agruparPorCombustible(List<Vehiculo> flota)`
```java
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
```

### 5.1 Evaluación en cortocircuito, qué pasaría exactamente si se cambiara el orden de los dos operandos, y qué pasaría si se usara & en vez de &&
Si se invierte aquí el orden de las expresiones de `electricosConCargaSuperiorA`, se intentará hacer el cast de `(CocheElectrico)` antes de evaluar `instanceof`, provocando una excepción `ClassCastException`. 

Luego, usar `&` en lugar de `&&` deshabilita la evaluación en cortocircuito y fuerza a evaluar siempre ambos operandos, desencadenando otra vez la `ClassCastException` de antes.

### 5.2 `CoordenadaPolar` por qué es static y no interna
Porque no necesita acceder al estado de ninguna instancia de la clase `Utils`. Además, si fuera interna debería cargar todas las líneas, y eso implica menos velocidad y más carga de memoria.

## Fase 6 — `Flota`: clase interna, iterador y clases anónimas
### `public void anadir(Vehiculo vehiculo)`
```java
public void anadir(Vehiculo vehiculo) {
    if (vehiculo == null) {
        throw new IllegalArgumentException("No puede ser valor nulo.");
    }

    vehiculos.add(vehiculo);
}
```

### `public Iterator<Vehiculo> iterator()`
```java
@Override
public Iterator<Vehiculo> iterator() {
    return vehiculos.iterator();
}
```

### `private class RecorridoFiltrado implements Iterator<Vehiculo>`
```java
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
```

### `public Iterable<Vehiculo> losQueCumplen(final Criterio criterio)`
```java
public Iterable<Vehiculo> losQueCumplen(final Criterio criterio) {
    return new Iterable<Vehiculo>() {
        @Override
        public Iterator<Vehiculo> iterator() {
            return new RecorridoFiltrado(criterio);
        }
    };
}
```

### `public void purgarSinMatricula()`
```java
public void purgarSinMatricula() {
    Iterator<Vehiculo> it = vehiculos.iterator();
    while (it.hasNext()) {
        Vehiculo v = it.next();

        if (v.getMatricula() == null || v.getMatricula().trim().isEmpty()) {
            it.remove();
        }
    }
}
```

### 6.1 `getVehiculos()` qué se rompería si devolviera la lista tal cual.
Devolviera la referencia de vehiculos en lugar de una `unmodifiableList`. No aplicaríamos el concepto de capsulación y se podría modificar atributos que no queremos que se toquen.

### 6.3 Por qué `RecorridoFiltrado` es interna y `CoordenadaPolar` no.
`RecorridoFiltrado` necesita el campo de instancia vehiculos de su objeto Flota, y `CoordenadaPolar` es estática, representa un valor por sí misma.

## Fase 7 — JavaDoc, `main` y entrega
### 7.1 Documentación
Repasado en lectura rápida, durante toda la práctica he visto que la documentación generada tenía las etiquetas que se mencionan ahora. Se genera /doc.

### 7.2 El programa principal
#### 7.2.1 Construya la flota con Flota.crearDesde(DATOS) y muestre por pantalla cuántos datos se descartaron.
```java
System.out.println("7.1 Construcción de la flota");
Flota flota = Flota.crearDesde(DATOS);
System.out.println("Flota creada: " + flota.tamano() + " vehículos");
```
#### 7.2.2 Imprima cuántos vehículos hay y el valor de Vehiculo.getTotalVehiculos(), y explique en un comentario por qué pueden no coincidir.
```java
// 7.2. Conteo de vehículos y explicación teórica
System.out.println("Paso 2: Conteo de vehículos en flota frente a total instanciado");
System.out.println("Vehículos en la flota: " + flota.tamano());
System.out.println("Total de vehículos instanciados: " + Vehiculo.getTotalVehiculos());
/*
 * <p>getTotalVehiculos() es un contador que se incrementa en el constructor de
 * Vehículo cada vez que se instancia uno.
 * flota.tamano() es la cantidad de elementos almacenados en la lista de la flota.
 * </p>
 */
```

#### 7.3. Ordene la flota por velocidad máxima y la liste.
```java
// 7.3. Ordene la flota por velocidad máxima y la liste.
System.out.println("\n7.3. Ordene la flota por velocidad máxima y la liste.");
List<Vehiculo> lista = new ArrayList<Vehiculo>(flota.getVehiculos());
Utils.ordenarPorVelocidadMaxima(lista);
        
for (Vehiculo v : lista) {
    System.out.println(v);
}
```

#### 7.4. La vuelva a ordenar con Utils.porOdometro(false) y la liste.
```java
// 7.4. La vuelva a ordenar con Utils.porOdometro(false) y la liste.
System.out.println("\n7.4. La vuelva a ordenar con Utils.porOdometro(false) y la liste.");
Collections.sort(lista, Utils.porOdometro(false));
        
for (Vehiculo v : lista) {
    System.out.println(v);
}
```

#### 7.5. Reposte un coche de combustible y provoque a propósito una CombustibleIncompatibleException capturada y explicada por pantalla.
```java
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
```

#### 7.6. Cargue un coche eléctrico y muestre su porcentaje de carga antes y después.
```java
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
```

#### 7.7. Haga despegar una aeronave, la haga ganar altura, intente repostarla en vuelo (excepción capturada), la haga aterrizar y la reposte ya en tierra.
```java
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
```

#### 7.8. Imprima el resultado de aeronavesEnVuelo, promedioCapacidadDepositos, vehiculoMasRodado, electricosConCargaSuperiorA(flota, 50), todosSuperan(flota, Vehiculo.VELOCIDAD_MINIMA_AUTOPISTA) y agruparPorCombustible.
```java
// 7.8. Imprima el resultado de aeronavesEnVuelo, promedioCapacidadDepositos, vehiculoMasRodado, electricosConCargaSuperiorA(flota, 50), todosSuperan(flota, Vehiculo.VELOCIDAD_MINIMA_AUTOPISTA) y agruparPorCombustible.
System.out.println("\n7.8. Imprima el resultado de aeronavesEnVuelo, promedioCapacidadDepositos, vehiculoMasRodado, electricosConCargaSuperiorA(flota, 50), todosSuperan(flota, Vehiculo.VELOCIDAD_MINIMA_AUTOPISTA) y agruparPorCombustible.");
System.out.println("Aeronaves en vuelo: " + Utils.aeronavesEnVuelo(lista));
System.out.println("Promedio de capacidad de depósitos: " + Utils.promedioCapacidadDepositos(lista) + " L");
System.out.println("Vehículo más rodado: " + Utils.vehiculoMasRodado(lista));
System.out.println("Eléctricos con carga mayor de 50%: " + Utils.electricosConCargaSuperiorA(lista, 50.0));
System.out.println("¿Todos superan la velocidad mínima de autopista?: " + Utils.todosSuperan(lista, Vehiculo.VELOCIDAD_MINIMA_AUTOPISTA));

System.out.println("\nAgrupar vehículos por combustible:");

Map<TipoCombustible, List<Vehiculo>> mapa = Utils.agruparPorCombustible(lista);

for (Map.Entry<TipoCombustible, List<Vehiculo>> entrada : mapa.entrySet()) {
    System.out.println(entrada.getKey() + " hay: " + entrada.getValue().size());
}
```

#### 7.9. Recorra flota.losQueCumplen(criterio) con los dos criterios anónimos de la fase 6.
```java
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
```

#### 7.10. Convierta las posiciones a polares y las liste.
```java
// 7.10. Convierta las posiciones a polares y las liste.
System.out.println("\n7.10. Convierta las posiciones a polares y las liste.");

List<Utils.CoordenadaPolar> polares = Utils.aPolares(lista);

for (int i = 0; i < lista.size(); i++) {
    System.out.println(lista.get(i).getMatricula() + " es " + polares.get(i));
}
```