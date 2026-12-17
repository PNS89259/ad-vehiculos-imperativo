# Proyecto de consolidación: gestión de una flota de vehículos

**Módulo:** Acceso a Datos (CFGS DAM) · **Repaso de Java 7** · **IDE:** IntelliJ IDEA

## Para qué sirve este proyecto

Este proyecto no añade materia nueva: obliga a usar, en un único programa que funciona, **todo lo que se ha repasado en los diez capítulos**. Cada requisito del enunciado está ahí porque fuerza a aplicar un concepto concreto (una clase abstracta, una interfaz, una clase anónima, el cortocircuito de los operadores lógicos, una colección, una excepción propia...). Al final del documento hay una tabla que dice exactamente qué punto del enunciado practica cada concepto.

Se entrega **por fases**. Cada fase se revisa por separado y ninguna depende de que la siguiente esté hecha.

![Las siete fases del proyecto y el bloque de teoría que practica cada una](img/fases_proyecto.svg)

| Fase | Qué se entrega |
|---|---|
| 1. Decisiones de diseño | `decisiones.md` |
| 2. Jerarquía de clases | Paquete `flota` compilando |
| 3. Interfaces e implementaciones | Paquete `flota` compilando |
| 4. Excepciones y construcción de la flota | Paquete `flota.excepciones`, `Flota.crearDesde` |
| 5. Colecciones y clase `Utils` | `Utils.java` |
| 6. Clase `Flota`: clase interna, iterador y clases anónimas | `Flota.java` |
| 7. JavaDoc, `main` y empaquetado | `doc/`, `Principal.java`, ZIP |

## Reglas del proyecto

Se aplican a todas las fases y se comprueban en todas ellas.

1. **Nivel de lenguaje Java 7.** Prohibidas las **lambdas**, los **streams** y los métodos `default` de interfaz. Todo lo que aquí se pide se resuelve con lo visto en los apuntes. (En IntelliJ: *File → Project Structure → Project → Language level: 8*, y no usar nada posterior a Java 7; `javac --release 7` ya no existe en los JDK modernos, por eso se compila con nivel 8 pero se escribe código de Java 7.)
2. **Ningún campo público.** Todos los atributos son `private` (o `protected` si hay una razón escrita en `decisiones.md`), y se accede a ellos por métodos.
3. **Nombres descriptivos.** Nada de variables de una letra, tampoco en los bucles: `vehiculo`, `indice`, `elemento`, `deposito`. Se permite la convención `E`, `T`, `K`, `V` solo para parámetros de tipo genérico.
4. **`@Override` siempre** que se sobrescriba o se implemente un método.
5. **Sin números mágicos:** los valores fijos van en constantes `static final` con nombre.
6. **Una clase por fichero**, salvo las clases anidadas que el enunciado pide expresamente.
7. **Codificación UTF-8** en el proyecto y en la generación de JavaDoc.
8. El proyecto **tiene que compilar** en cada entrega. Una fase que no compila se devuelve sin revisar.

## 1. El escenario

Una empresa de transporte gestiona una **flota** heterogénea: coches de combustión, coches eléctricos, coches híbridos y aeronaves ligeras. De cada vehículo se conocen su matrícula, su velocidad actual, la velocidad máxima que puede alcanzar, el **odómetro** (los kilómetros acumulados) y su posición en un plano mediante dos coordenadas. Los que gastan combustible tienen un depósito; los eléctricos, una batería; los híbridos, las dos cosas. Las aeronaves, además, vuelan: despegan, ganan y pierden altura y aterrizan.

El programa final debe poder construir la flota a partir de unos datos de partida, operar con ella (repostar, cargar, acelerar, mover, despegar) y **sacar informes por pantalla**: ordenarla, filtrarla, agruparla y hacer cálculos.

> **Nota:** en este proyecto los datos van en un array de cadenas dentro del propio programa y todo sale por consola. Leerlos y escribirlos en ficheros y bases de datos es precisamente lo que viene después en el módulo; aquí se repasa el lenguaje.

### 1.1 Qué está mal en el modelo de partida

El modelo del que partimos es este:

![El modelo de partida y sus seis defectos](img/modelo_partida.svg)

Tiene **seis defectos**, marcados en rojo en el dibujo. Hay que localizarlos y justificar el arreglo de cada uno:

1. `matricula` aparece en `Vehiculo` **y** en `Coche`. Un campo repetido en la subclase **oculta** al de la superclase y acaba en dos valores distintos para lo mismo.
2. `litrosDeposito`, `capacidadDeposito` y `tipoCombustible` están **copiados** en `Coche` y en `Aeronave`. Tres campos que siempre viajan juntos son, en realidad, **un objeto**.
3. `tipoCombustible` es un `char`. Nada impide escribir `'X'`. Hay un tipo de Java pensado para esto.
4. `estaVolandoSiNo` mezcla el nombre y el tipo. Un booleano se llama `volando` y se consulta con `estaVolando()`.
5. `Vehiculo` es instanciable: `new Vehiculo(...)` crearía un vehículo que no es nada en concreto y no sabría responder a `describir()`.
6. `totalVehiculos` está declarado como un atributo más, cuando es un dato **de la clase**, no de cada objeto.

> Estos seis puntos se razonan en clase antes de empezar. El arreglo de cada uno tiene nombre y apellidos en la teoría: ocultación de campos, composición frente a duplicación, tipos enumerados, convenios de nombres, clases abstractas y miembros `static`.

## Fase 1 — Decisiones de diseño

Antes de escribir código hay que dejar por escrito **cómo va a quedar el modelo corregido** y por qué. Se entrega un fichero `decisiones.md` de **media página** que responda, una por una, a estas cinco preguntas:

1. ¿Por qué `Vehiculo` y `Coche` son abstractas y las demás no?
2. ¿Por qué `Deposito` y `Bateria` son clases aparte y no campos sueltos dentro de cada vehículo? ¿Qué relación las une a sus vehículos: «es un» o «tiene un»?
3. ¿Por qué `CocheHibrido` puede implementar `Repostable` y `Electrico` a la vez, y en cambio no podría heredar de dos clases?
4. ¿Qué campos suben a `Vehiculo`, cuáles bajan a las subclases y con qué criterio se decide?
5. ¿Por qué `Flota` **contiene** una lista de vehículos en vez de **heredar** de `ArrayList<Vehiculo>`? Nombra dos métodos que heredaría y que no deberían estar en su interfaz pública.

Estas cinco respuestas se escriben **antes de leer la fase 2**. El modelo corregido está dibujado al principio de esa fase, así que el ejercicio consiste en razonarlo primero, con el dibujo del modelo de partida delante, y comprobarlo después. No hay que dibujar nada: el diagrama lo da el enunciado.

Este mismo fichero se va ampliando en las fases siguientes: cada vez que el enunciado diga «en `decisiones.md`...», se añade ahí la respuesta, con el número de la fase delante.

## Fase 2 — La jerarquía

**Qué se entrega:** el paquete `flota` compilando sin un solo error, y el apartado «Fase 2» de `decisiones.md`.

Este es el modelo que hay que construir. Es el resultado de arreglar los seis defectos del apartado 1.1:

![El modelo corregido: lo que hay que implementar](img/modelo_corregido.svg)

Debajo del dibujo está la clave de los cuatro tipos de línea que se usan en los tres diagramas del enunciado: **extiende**, **implementa**, **composición** y **agregación**. Conviene mirarla una vez antes de seguir.

En esta fase hay que escribir **8 declaraciones de clase, 6 modificadores sueltos y 15 cuerpos de método**. Todo lo demás del esqueleto ya viene hecho.

### Tarea 2.1 — Escribe las ocho declaraciones de clase

El esqueleto **no compila tal cual**, y es intencionado: las clases del modelo están escritas como clases sueltas, sin conectar entre sí. En el código, los sitios están señalados con comentarios `// TODO (fase 2)`.

El dibujo de arriba dice qué hereda de qué y qué interfaces ofrece cada clase. **Tu trabajo aquí es traducirlo a código: abre estos ocho ficheros y completa su línea `public class ...`** con lo que corresponda (`abstract`, `extends`, `implements`). Antes de mirar el dibujo deberías tener ya tu propia respuesta escrita en `decisiones.md`, de la fase 1.

| Fichero | Qué falta en su declaración |
|---|---|
| `Vehiculo` | si la clase se puede instanciar y qué interfaz del JDK la hace ordenable |
| `Coche` | si se puede instanciar, de quién hereda y qué interfaz ofrece |
| `CocheCombustible` | de quién hereda y qué interfaz ofrece |
| `CocheElectrico` | de quién hereda y qué interfaz ofrece |
| `CocheHibrido` | de quién hereda y **qué dos** interfaces ofrece |
| `Aeronave` | de quién hereda y **qué tres** interfaces ofrece |
| `Flota` | qué interfaz del JDK la hace recorrible con `for-each`, y con qué tipo genérico |
| `Utils` | el modificador que impide heredar de ella, y los dos que necesita `CoordenadaPolar` |

Mientras falten, el compilador dará unos 46 errores, todos de tres tipos:
`method does not override or implement a method from a supertype`,
`constructor Object in class Object cannot be applied to given types` y
`Vehiculo is not abstract and does not override abstract method describir()`.
Los tres significan lo mismo: la clase todavía no está enganchada a la jerarquía. **Hazlo de arriba abajo y compila después de cada clase** —`Vehiculo`, `Coche`, los tres coches, `Aeronave`, `Flota` y `Utils`—: verás cómo los errores caen en bloque. **[Teoría: clases abstractas, herencia, interfaces como tipo]**

### Tarea 2.2 — Añade los seis modificadores que faltan

Estos **no dan error de compilación**: son decisiones de diseño y se revisan en la defensa.

**Añade el modificador que falta en cada sitio y justifícalo en una línea en `decisiones.md`:**

| Dónde | Pista |
|---|---|
| `Vehiculo.VELOCIDAD_MINIMA_AUTOPISTA` | es una constante compartida por todos los vehículos |
| `Vehiculo.matricula` | se asigna una vez y no debe cambiar jamás |
| `Vehiculo.getMatricula()` | ninguna subclase debe poder sobrescribirlo |
| `Utils` | nadie debe poder heredar de una clase de utilidades |
| `Utils.CoordenadaPolar` | no necesita ningún objeto `Utils` para existir, y tampoco se hereda (faltan **dos**) |
| el parámetro de `Flota.losQueCumplen(...)` | sin él, la clase anónima de dentro no puede usarlo (Java 7) |

Solo el de `CoordenadaPolar` acabará dando error, y no ahora: saltará en la fase 5, al escribir `Utils.aPolares`. **[Teoría: `final` en constantes, campos, métodos y clases; `static` en clases anidadas; captura de variables en clases anónimas]**

### Tarea 2.3 — Lee `TipoCombustible` y contesta dos preguntas

El tipo enumerado **viene entero en el esqueleto**; no hay que escribirlo:

```java
public enum TipoCombustible {
    GASOLINA('G', "Gasolina 95"),
    GASOLEO('D', "Gasóleo A"),
    QUEROSENO('Q', "Queroseno Jet A-1");
    // campos private final, constructor, captadores y desdeCodigo(char)
}
```

**Lo que tienes que hacer:**

1. Ábrelo y localiza el constructor y el método `public static TipoCombustible desdeCodigo(char codigo)`.
2. Responde en `decisiones.md`, dos líneas: **(a)** qué defecto del apartado 1.1 arregla este enumerado y qué error concreto deja de ser posible al usarlo en vez de un `char`; **(b)** por qué `desdeCodigo` lanza `IllegalArgumentException` y no una excepción comprobada. **[Teoría: tipos enumerados, miembros `static`, excepción no comprobada]**

### Tarea 2.4 — Escribe los siete métodos de `Vehiculo`

Los campos y todos los captadores ya están. **Escribe estos siete cuerpos**, que en el esqueleto son `throw new UnsupportedOperationException("Pendiente: fase 2")`:

| Método | Qué tiene que hacer | Teoría que practica |
|---|---|---|
| `protected Vehiculo(String matricula, double velocidadMaxima)` | valida la matrícula con `PATRON_MATRICULA` y, si no cuadra, lanza `MatriculaInvalidaException`; incrementa el contador de vehículos | expresiones regulares, constructor protegido, excepción comprobada |
| `public void mover(double metrosX, double metrosY)` | actualiza la posición y **suma al odómetro** la distancia recorrida (Pitágoras, con `Math.sqrt` y `Math.pow`) | estado del objeto |
| `protected void fijarVelocidad(double nuevaVelocidad)` | si es negativa o supera `velocidadMaxima`, lanza `VelocidadNoPermitidaException` | encapsulación, excepción no comprobada |
| `@Override public String toString()` | se apoya en `describir()` | polimorfismo: el `toString` de la superclase llama al método sobrescrito de la subclase |
| `@Override public boolean equals(Object otro)` | dos vehículos son el mismo si tienen la misma matrícula | contrato `equals` |
| `@Override public int hashCode()` | coherente con `equals` | contrato `hashCode` |
| `@Override public int compareTo(Vehiculo otro)` | orden natural **por velocidad máxima**, con `Double.compare`. **Restar está prohibido** | `Comparable`, orden natural |

Además, **deja declarado** `public abstract String describir();` sin cuerpo, y responde en `decisiones.md`, una línea: por qué restar dos `double` es mala idea en un `compareTo`. **[Teoría: método abstracto]**

### Tarea 2.5 — Escribe los cuatro `describir()`

Cada clase concreta se presenta a su manera, en **una sola línea legible**. El esqueleto los tiene pendientes en `CocheCombustible`, `CocheElectrico`, `CocheHibrido` y `Aeronave`.

**Escribe los cuatro** de forma que la salida se parezca a esto:

```
Coche de combustión 1234BCD, 5 plazas, 0.0/55.0 l de Gasolina 95
Coche eléctrico 5678JKL, 5 plazas, batería al 0 %
Coche híbrido 9012RST, 5 plazas, 0.0/45.0 l de Gasolina 95, modo eléctrico
Aeronave Taxi aereo (7788CDF), 6 pasajeros, en tierra
```

`Coche` no tiene `describir()` propio: es abstracta y lo deja para sus hijas. Sí tiene el campo `numeroPlazas` y su captador, que ya vienen hechos. **[Teoría: sobrescritura, clase abstracta que no implementa todo]**

### Tarea 2.6 — Escribe los cuatro métodos de `Deposito` y `Bateria`

Ninguna de las dos hereda de nada: son **piezas** que un vehículo tiene. Es el ejemplo de manual de composición frente a herencia:

![Quién tiene a quién: composición y agregación](img/composicion_agregacion.svg)

Fíjate en la diferencia que marca el dibujo, porque es la pregunta de defensa más repetida: el **rombo relleno** dice que un `Deposito` no tiene vida propia —lo crea su vehículo en el constructor y desaparece con él—, mientras que el **rombo hueco** de la parte de arriba dice que los vehículos existen antes de entrar en la flota y siguen existiendo si la flota se borra. En Java las dos se escriben igual, con un campo; lo que cambia es quién hace el `new` y quién se queda con la única referencia. La agregación `Flota`–`Vehiculo` se programa en la fase 6.

Los captadores, el `toString` y `Bateria.porcentaje()` ya están hechos.

**Escribe estos cuatro cuerpos:**

| Método | Qué tiene que hacer |
|---|---|
| `Deposito.llenar(double litrosAnadidos, TipoCombustible tipoAnadido)` | si el tipo no coincide con el del depósito, lanza `CombustibleIncompatibleException`; si rebosa, el depósito queda lleno y **devuelve el sobrante** en vez de perderlo en silencio; si la cantidad es negativa, `IllegalArgumentException` |
| `Deposito.consumir(double litrosPedidos)` | devuelve los litros **realmente** servidos, que pueden ser menos de los pedidos |
| `Bateria.cargar(double kilovatiosHora)` | nunca supera la capacidad máxima |
| `Bateria.descargar(double kilovatiosHora)` | si no hay esa energía, lanza `CargaInsuficienteException`; si la hay, la descuenta y la devuelve |

Documenta en el JavaDoc de `llenar` y de `consumir` qué pasa con lo que sobra o lo que falta: quien llame al método tiene que poder saberlo sin leer el código. **[Teoría: composición, excepciones comprobadas, contrato documentado]**

### Tarea 2.7 — Comprueba antes de entregar

```
javac --release 8 -encoding UTF-8 -d out -sourcepath src src/flota/*.java src/flota/excepciones/*.java
```

No debe dar **ningún** error. Los métodos de las fases siguientes seguirán lanzando `UnsupportedOperationException`: eso es correcto, todavía no toca.

## Fase 3 — Las interfaces

**Qué se entrega:** el paquete `flota` compilando, con **20 métodos nuevos escritos**, y el apartado «Fase 3» de `decisiones.md`.

Las cuatro interfaces **vienen escritas en el esqueleto** y no hay que tocarlas: son el contrato que tienes que cumplir. Léelas antes de empezar y fíjate en que ninguna tiene cuerpo en sus métodos (estamos en Java 7).

```java
public interface Acelerable {
    double INCREMENTO_POR_DEFECTO = 10.0;        // recuerda: public static final implícito
    void acelerar(double incremento);
    void frenar(double decremento);
    void detener();
}

public interface Volable {
    int ALTURA_MINIMA_CRUCERO = 300;
    void despegar();
    void aterrizar();
    void ganarAltura(int metros);
    void perderAltura(int metros);
    boolean estaVolando();
    int getAlturaVuelo();
}

public interface Repostable {
    void repostar(double litros, TipoCombustible tipo) throws CombustibleIncompatibleException;
    double litrosDisponibles();
    double capacidadDeposito();
    TipoCombustible getTipoCombustible();
}

public interface Electrico {
    void cargarBateria(double kilovatiosHora);
    double totalCargaBateria();
    double porcentajeCarga();
}
```

Esto es lo que hay que conectar, y con qué contrato:

![Las cuatro interfaces y quién las implementa](img/interfaces_modelo.svg)

La misma información, para comprobarla clase por clase:

| Clase | `Acelerable` | `Volable` | `Repostable` | `Electrico` |
|---|---|---|---|---|
| `CocheCombustible` | heredado de `Coche` | — | Sí | — |
| `CocheElectrico` | heredado de `Coche` | — | — | Sí |
| `CocheHibrido` | heredado de `Coche` | — | Sí | Sí |
| `Aeronave` | Sí | Sí | Sí | — |

**[Teoría: una clase implementa todas las interfaces que quiera y hereda de una sola clase]**

**Tu tarea: escribir los 20 cuerpos de método que esa tabla exige**, repartidos así — `Coche` 3 (`acelerar`, `frenar`, `detener`, apoyándose en `fijarVelocidad`; las tres clases de coche los heredan y **no se repiten en ninguna**), `CocheCombustible` 2, `CocheElectrico` 1, `CocheHibrido` 5 y `Aeronave` 9. Todos están marcados con `Pendiente: fase 3`.

Además, estos tres requisitos:

1. En `CocheHibrido`, el campo `private boolean modoElectrico` y su consultor `isModoElectrico()` ya están. **Escribe `public void alternarModo()`** y haz que su `acelerar` consuma batería cuando esté en modo eléctrico y combustible cuando no, **llamando a `super.acelerar(...)`** para no repetir el control de velocidad. **[Teoría: sobrescritura y llamada a `super`]**
2. **Evolución de una interfaz.** `Repostable` se publicó en su día con el método `void repostar(double litros, char codigoCombustible)`. Manténlo en el código, márcalo con `@Deprecated` y con la etiqueta `@deprecated` de JavaDoc indicando cuál es el sustituto, e impleméntalo delegando en el método nuevo con `TipoCombustible.desdeCodigo(...)`. En `decisiones.md`, dos líneas: por qué en Java 7 no se puede añadir un método a una interfaz publicada sin romper a quien la implementa, y qué alternativa existía. **[Teoría: anotaciones `@Deprecated`, evolución de interfaces]**
3. Una aeronave **no puede repostar en vuelo**: si `estaVolando()` es cierto, `repostar` lanza `ManiobraNoPermitidaException`. **[Teoría: excepción no comprobada, invariantes de estado]**

## Fase 4 — Excepciones y construcción de la flota

### 4.1 Excepciones propias

Las cinco **vienen escritas en el esqueleto**, con sus dos constructores (uno con mensaje y otro con mensaje y causa), y la de combustible además guarda el tipo esperado y el recibido. No hay que escribirlas. **Lo que tienes que hacer es leerlas y justificarlas:**

| Excepción | Extiende | Cuándo se lanza |
|---|---|---|
| `MatriculaInvalidaException` | `Exception` (comprobada) | La matrícula no cumple el patrón |
| `CombustibleIncompatibleException` | `Exception` (comprobada) | Se reposta gasóleo en un depósito de gasolina |
| `CargaInsuficienteException` | `Exception` (comprobada) | Se pide a la batería más energía de la que tiene |
| `ManiobraNoPermitidaException` | `IllegalStateException` (no comprobada) | Despegar dos veces, ganar altura en tierra, repostar en vuelo |
| `VelocidadNoPermitidaException` | `IllegalArgumentException` (no comprobada) | Velocidad negativa o por encima de la máxima |

**Escribe en `decisiones.md`, tres líneas:** por qué las tres primeras son comprobadas y las dos últimas no, qué criterio distingue un caso del otro, y para qué sirve el constructor que recibe una causa. **[Teoría: jerarquía de `Throwable`, comprobadas frente a no comprobadas, excepciones encadenadas]**

### 4.2 Construir la flota a partir de los datos de partida

**Qué se entrega:** un único método, `public static Flota crearDesde(String[] lineasDatos)`, en `Flota`. Es el método más largo del proyecto y el que más teoría concentra.

Los datos vienen en un array de cadenas que ya está escrito en `Principal`: una cadena por vehículo, campos separados por `;`, y las cadenas vacías se ignoran.

```java
private static final String[] DATOS = {
    "COCHE_COMBUSTIBLE;1234BCD;180;5;55;G",
    "COCHE_ELECTRICO;5678JKL;160;5;58",
    "COCHE_HIBRIDO;9012RST;175;5;45;G;13",
    "AERONAVE;3344YZB;320;4;Avioneta escuela;190;Q",
    // ...
};
```

El primer campo dice el tipo; los dos siguientes son, para todos, la matrícula y la velocidad máxima. A partir de ahí, cada tipo tiene los suyos:

| Tipo | Campos propios |
|---|---|
| `COCHE_COMBUSTIBLE` | `plazas;capacidadDeposito;codigoCombustible` |
| `COCHE_ELECTRICO` | `plazas;capacidadBateriaKwh` |
| `COCHE_HIBRIDO` | `plazas;capacidadDeposito;codigoCombustible;capacidadBateriaKwh` |
| `AERONAVE` | `pasajeros;nombre;capacidadDeposito;codigoCombustible` |

Requisitos:

1. **Un dato con formato incorrecto no aborta la construcción**: se cuenta, se avisa **por pantalla** diciendo en qué posición del array estaba, y se sigue con el siguiente. Al terminar, el método imprime cuántos se descartaron y devuelve la flota con los que sí valían. El array de ejemplo trae **dos** datos mal a propósito.
2. **Multi-catch.** Las excepciones que se capturan dentro del bucle se tratan en un solo `catch` (`MatriculaInvalidaException | IllegalArgumentException | ArrayIndexOutOfBoundsException`). Cuidado: `NumberFormatException` **no** puede ir en esa lista, y en `decisiones.md` hay que decir por qué en una línea. **[Teoría: multi-catch, alternativas que no pueden ser parientes]**
3. **Capturar o declarar.** El troceado de una cadena se hace en un método aparte, `private static Vehiculo construir(String[] campos) throws MatriculaInvalidaException`, que **no captura nada**: declara la excepción y la deja subir. Quien la captura es el bucle de `crearDesde`. En `decisiones.md`, una línea: por qué es mejor así que capturarla dentro de `construir`. **[Teoría: capturar o declarar, propagación]**
4. Prohibido el `catch` vacío y prohibido `catch (Exception)` a lo bruto. Cada mensaje que se imprima tiene que decir **qué** dato falló y **por qué**. **[Teoría: no tragarse las excepciones]**
5. `Vehiculo.getTotalVehiculos()` y `flota.tamano()` pueden no coincidir. Averigua en qué caso y déjalo explicado en el JavaDoc del método. **[Teoría: miembros `static`, orden de ejecución del constructor]**

## Fase 5 — Colecciones y la clase `Utils`

**Qué se entrega:** `Utils.java` completo (9 métodos) y el apartado «Fase 5» de `decisiones.md`.

La clase y el constructor privado ya están en el esqueleto; el `final` de la clase es uno de los seis modificadores de la tarea 2.2. **Escribe en `decisiones.md` una línea:** qué consigue esa pareja `final` + constructor privado. **[Teoría: `final` en clases, miembros estáticos]**

**Escribe los nueve métodos de la tabla.** Todos son `static` y ninguno modifica la lista que recibe, salvo el primero:

| Método | Qué hace |
|---|---|
| `static void ordenarPorVelocidadMaxima(List<Vehiculo> flota)` | Ordena **en su sitio** usando el orden natural (`Collections.sort`) |
| `static Comparator<Vehiculo> porOdometro(final boolean ascendente)` | Devuelve un comparador creado con una **clase anónima**; el parámetro capturado es `final` |
| `static List<Aeronave> aeronavesEnVuelo(List<Vehiculo> flota)` | Las aeronaves que están volando |
| `static double promedioCapacidadDepositos(List<Vehiculo> flota)` | Media de la capacidad de los depósitos; con lista vacía o sin repostables devuelve `0` y lo documenta |
| `static Vehiculo vehiculoMasRodado(List<Vehiculo> flota)` | El de mayor odómetro; con lista vacía lanza `NoSuchElementException` |
| `static List<CocheElectrico> electricosConCargaSuperiorA(List<Vehiculo> flota, double porcentaje)` | Los coches eléctricos por encima de ese porcentaje de carga |
| `static List<CoordenadaPolar> aPolares(List<Vehiculo> flota)` | Convierte `(posicionX, posicionY)` en radio y ángulo |
| `static boolean todosSuperan(List<Vehiculo> flota, double velocidadMinima)` | Cierto si **todos** superan esa velocidad máxima |
| `static Map<TipoCombustible, List<Vehiculo>> agruparPorCombustible(List<Vehiculo> flota)` | Agrupa los repostables por tipo de combustible |

Requisitos concretos de esta fase:

1. **Cortocircuito obligatorio.** En `electricosConCargaSuperiorA`, la condición se escribe en una sola línea:

   ```java
   if (vehiculo instanceof CocheElectrico
           && ((CocheElectrico) vehiculo).porcentajeCarga() > porcentaje) {
   ```

   En `decisiones.md`, dos líneas: qué pasaría exactamente si se cambiara el orden de los dos operandos, y qué pasaría si se usara `&` en vez de `&&`. **[Teoría: evaluación en cortocircuito, `instanceof` y conversión descendente]**
2. **Clase anidada estática.** `CoordenadaPolar` se declara **dentro** de `Utils`, con `radio` y `anguloGrados` `private final`, captadores y `toString()`. Una línea en `decisiones.md` sobre por qué es `static` y no interna. **[Teoría: clase anidada estática]**
3. **Clase anónima.** `porOdometro` devuelve un `Comparator<Vehiculo>` construido con una clase anónima que usa el parámetro `final ascendente`: ascendente o descendente según el argumento. **[Teoría: clase anónima, captura de variables]**
4. **Agrupación con mapa.** `agruparPorCombustible` usa un `EnumMap<TipoCombustible, List<Vehiculo>>` o un `HashMap`; los coches eléctricos puros **no aparecen** en el resultado, y eso se documenta en el JavaDoc del método. **[Teoría: mapas, patrón "buscar la lista y crearla si no está"]**
5. **Sin duplicar recorridos:** ningún método recorre la lista dos veces si puede hacerlo una.
6. Ningún método de `Utils` modifica la lista que recibe, salvo `ordenarPorVelocidadMaxima`, que lo hace a propósito y lo dice en su JavaDoc.

## Fase 6 — `Flota`: clase interna, iterador y clases anónimas

**Qué se entrega:** `Flota.java` completo (4 métodos y una clase interna nueva) y el apartado «Fase 6» de `decisiones.md`.

Los campos, el constructor, `tamano()` y `getVehiculos()` ya vienen hechos:

```java
public class Flota /* la declaración la completaste en la tarea 2.1 */ {
    private final String nombre;
    private final List<Vehiculo> vehiculos = new ArrayList<Vehiculo>();
}
```

Lo que hay que escribir:

Recuerda el rombo hueco del dibujo de la tarea 2.6: la flota **agrega** vehículos, no los compone. Por eso `anadir` recibe un vehículo ya construido y `purgarSinMatricula` lo saca de la lista sin destruirlo.

1. **`public void anadir(Vehiculo vehiculo)`**, que rechace el nulo. Fíjate en que `getVehiculos()`, ya escrito, devuelve una vista no modificable (`Collections.unmodifiableList`): **explica en `decisiones.md`, una línea, qué se rompería si devolviera la lista tal cual**. **[Teoría: composición frente a herencia, colecciones no modificables]**
2. `@Override public Iterator<Vehiculo> iterator()` para poder escribir `for (Vehiculo vehiculo : flota)`. **[Teoría: `Iterable`, `for-each`]**
3. **Clase interna** (sin `static`) `private class RecorridoFiltrado implements Iterator<Vehiculo>`, que recorre solo los vehículos que cumplen un criterio y usa directamente la lista de **su** flota. Su `remove()` lanza `UnsupportedOperationException`. En `decisiones.md`, una línea: por qué esta sí es interna y `CoordenadaPolar` no. **[Teoría: clase interna, iterador]**
4. La interfaz `public interface Criterio { boolean cumple(Vehiculo vehiculo); }` **ya viene escrita en el esqueleto**; no la toques. **Escribe `public Iterable<Vehiculo> losQueCumplen(final Criterio criterio)`**, que devuelve un `Iterable` **anónimo** cuyo `iterator()` devuelve un `RecorridoFiltrado`. **[Teoría: interfaz de un solo método, clase anónima, captura `final`]**
5. En el `main`, dos criterios escritos como **clases anónimas**: "los que superan los 170 km/h" y "los que están en la mitad norte del plano" (`posicionY > 0`). **[Teoría: clase anónima como parámetro]**
6. Un método `public void purgarSinMatricula()` que recorra la colección con un `Iterator` explícito y borre con `iterador.remove()`. Explica en JavaDoc por qué no se puede borrar dentro de un `for-each`. **[Teoría: `ConcurrentModificationException`, `Iterator.remove`]**

## Fase 7 — JavaDoc, `main` y entrega

### 7.1 Documentación

- **Todas** las clases, interfaces, constructores y métodos `public` y `protected` documentados con `/** ... */`.
- Primera frase = resumen: una oración corta terminada en punto, porque es la que sale en el índice.
- Etiquetas obligatorias donde procedan: `@param` para cada parámetro, `@return` si devuelve algo, `@throws` por cada excepción lanzada o declarada (incluidas las no comprobadas que el método pueda lanzar), `@author` y `@version` en cada clase.
- `{@code ...}` para el código dentro del texto: escribir `List<Vehiculo>` a pelo rompe la documentación. **[Teoría: JavaDoc]**
- Generación sin avisos:

  ```
  javadoc -d doc -private -author -encoding UTF-8 -charset UTF-8 -sourcepath src -subpackages flota
  ```

  Se entrega la carpeta `doc/` generada, y **no** deben salir avisos de *doclint*.

### 7.2 El programa principal

`Principal.java` con un `main` que, por este orden:

1. Construya la flota con `Flota.crearDesde(DATOS)` y muestre por pantalla cuántos datos se descartaron.
2. Imprima cuántos vehículos hay y el valor de `Vehiculo.getTotalVehiculos()`, y explique en un comentario por qué pueden no coincidir.
3. Ordene la flota por velocidad máxima y la liste.
4. La vuelva a ordenar con `Utils.porOdometro(false)` y la liste.
5. Reposte un coche de combustible y **provoque a propósito** una `CombustibleIncompatibleException` capturada y explicada por pantalla.
6. Cargue un coche eléctrico y muestre su porcentaje de carga antes y después.
7. Haga despegar una aeronave, la haga ganar altura, intente repostarla en vuelo (excepción capturada), la haga aterrizar y la reposte ya en tierra.
8. Imprima el resultado de `aeronavesEnVuelo`, `promedioCapacidadDepositos`, `vehiculoMasRodado`, `electricosConCargaSuperiorA(flota, 50)`, `todosSuperan(flota, Vehiculo.VELOCIDAD_MINIMA_AUTOPISTA)` y `agruparPorCombustible`.
9. Recorra `flota.losQueCumplen(criterio)` con los dos criterios anónimos de la fase 6.
10. Convierta las posiciones a polares y las liste.

Cada bloque, precedido de un `System.out.println` con un título, para que la salida se lea de un vistazo.

### 7.3 Entrega

ZIP con el nombre `ApellidosNombre_Flota.zip` que contenga:

```
src/flota/...          código fuente (los datos de ejemplo van dentro de Principal)
doc/                   JavaDoc generado
decisiones.md          las respuestas pedidas en cada fase
```

**No** se incluyen `out/`, `target/`, `.idea/` ni ficheros `.class`.

## Requisitos transversales

Se miran en todas las fases y restan si fallan:

- Encapsulación: ningún campo accesible desde fuera sin pasar por un método.
- `final` en todo campo que no deba cambiar después del constructor.
- Sin código repetido entre las tres clases de coche: lo común está en `Coche`.
- Sin `System.out.println` dentro de las clases del modelo; la salida por pantalla es cosa de `Principal` (la única excepción es el aviso de líneas descartadas de la fase 4).
- Ninguna excepción se traga en silencio.

## Tabla: qué punto practica cada concepto

| Concepto de la teoría | Capítulo | Dónde se exige |
|---|---|---|
| Evaluación en cortocircuito | 1 | Fase 5, requisito 1 |
| Expresiones regulares | 9 | Fase 2, validación de la matrícula |
| Tipos enumerados | 2 | Fase 2, `TipoCombustible` |
| `static`, constantes y contadores | 2 | Fase 2, `totalVehiculos` y las constantes de las interfaces |
| `equals` y `hashCode` | 2, 7 | Fase 2, identidad por matrícula |
| Objetos inmutables y `final` | 2 | Fase 2 (`matricula`), fase 5 (`Utils`), fase 6 (captura en anónimas) |
| Composición frente a herencia | 3 | `Deposito`, `Bateria`, `Flota` |
| Clases y métodos abstractos | 3 | Fase 2, apartado 2.0, `Vehiculo` y `Coche` |
| Declarar la jerarquía: `extends` frente a `implements` | 3, 4 | Fase 2, apartado 2.0, las ocho declaraciones |
| Sobrescritura y `super` | 3 | Fase 3, `CocheHibrido.acelerar` |
| Polimorfismo y tipo real del objeto | 3 | Fase 2 (`toString` que llama a `describir`), fase 5 (recorridos de `List<Vehiculo>`) |
| `instanceof` y conversión descendente | 3 | Fase 5, métodos de filtrado |
| Interfaces como contrato y como tipo | 4 | Fase 3 completa |
| Varias interfaces en una clase | 4 | `CocheHibrido`, `Aeronave` |
| Evolución de una interfaz | 4 | Fase 3, requisito 2 |
| `Comparable` y `Comparator` | 4, 7 | Fase 2 (`compareTo`) y fase 5 (`porOdometro`) |
| Clase anidada estática | 5 | Fase 5, `CoordenadaPolar` |
| Clase interna | 5 | Fase 6, `RecorridoFiltrado` |
| Clases anónimas | 5 | Fase 5 (comparador) y fase 6 (criterios) |
| Captura de variables `final` | 5 | Fase 5 y fase 6 |
| Excepciones comprobadas y no comprobadas | 6 | Fase 4 completa |
| Excepciones propias y encadenadas | 6 | Fase 4, constructores con causa |
| Multi-catch | 6 | Fase 4, bucle de construcción |
| Capturar o declarar, propagación | 6 | Fase 4, requisito 3 |
| Listas, mapas y conjuntos | 7 | Fase 5 y fase 6 |
| `Iterable`, `Iterator` y borrado seguro | 7 | Fase 6, requisitos 2, 3 y 6 |
| Colecciones no modificables | 7 | Fase 6, `getVehiculos` |
| Anotaciones `@Override` y `@Deprecated` | 8 | Reglas del proyecto y fase 3 |
| JavaDoc completo y sin avisos | 10 | Fase 7 |

## Preguntas de defensa

Se responden oralmente, con el código delante:

1. Enseña una línea en la que el tipo de la variable y el tipo real del objeto sean distintos. ¿Quién decide qué método se ejecuta?
2. ¿Qué pasa si quitas el `final` del parámetro capturado por la clase anónima de `porOdometro`? Pruébalo y lee el mensaje del compilador.
3. ¿Por qué `CoordenadaPolar` es anidada estática y `RecorridoFiltrado` interna? ¿Qué se rompe si las intercambias?
4. Cambia el orden de los operandos del `&&` de la fase 5 y ejecuta. ¿Qué excepción sale y por qué?
5. Borra `hashCode()` de `Vehiculo` y mete dos vehículos con la misma matrícula en un `HashSet`. ¿Cuántos quedan? ¿Por qué?
6. ¿Por qué `MatriculaInvalidaException` es comprobada y `VelocidadNoPermitidaException` no?
7. Mete `NumberFormatException` en el multi-catch de la fase 4 y compila. Lee el mensaje del compilador y explícalo.
8. ¿Qué imprime `Vehiculo.getTotalVehiculos()` si uno de los datos estaba mal? ¿Coincide con el tamaño de la flota? ¿Por qué?
9. Intenta añadir un método nuevo a `Repostable` sin tocar nada más. ¿Qué dice el compilador y qué clases dejan de compilar?
10. Borra un vehículo dentro de un `for-each` sobre la flota. ¿Qué excepción salta y cuál es la forma correcta?

## Esqueleto de partida

Con este enunciado se entrega `Esqueleto_flota.zip`, con la estructura de paquetes, las interfaces completas, las excepciones y las cabeceras de todas las clases y métodos que el enunciado pide.

**No compila tal cual**: faltan las ocho declaraciones del apartado 2.0, y completarlas es la primera tarea. A partir de ahí, los cuerpos que quedan por escribir están sustituidos por `throw new UnsupportedOperationException("Pendiente: fase N")`.

Para hacerse una idea del volumen:

| | |
|---|---|
| Declaraciones de clase que completar | 8 |
| Modificadores sueltos (`final`, `static`) que añadir | 6 |
| Métodos pendientes | **49** |
| Líneas de código que hay que escribir, sin comentarios | unas **350** |

Vienen ya resueltos, para no perder tiempo en código mecánico: el enum `TipoCombustible`, las cinco excepciones, las cinco interfaces, `Criterio`, y **todos los captadores y delegaciones de una línea** de todas las clases. La clase `Deposito` se entrega casi completa como ejemplo del nivel de detalle y de documentación que se espera.
