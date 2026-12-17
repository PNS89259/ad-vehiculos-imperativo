# Esqueleto de partida — Proyecto Flota de vehículos

## Importante: este esqueleto NO compila todavía

Y no es un fallo: es la primera tarea. A las clases del modelo **les faltan las
declaraciones** (`abstract`, `extends`, `implements`, algún `final` y algún `static`).
Están marcadas con comentarios `// TODO (fase 2)` que plantean la pregunta, no la
respuesta. Hasta que no las completes, el compilador dará unos 46 errores, todos de
estos tres tipos:

```
error: method does not override or implement a method from a supertype
error: constructor Object in class Object cannot be applied to given types
error: Vehiculo is not abstract and does not override abstract method describir()
```

Los tres dicen lo mismo: *«esta clase todavía no está conectada con la jerarquía»*.
En cuanto escribas las ocho declaraciones que faltan, desaparecen los 46 de golpe.

**Consejo:** hazlo de arriba abajo y compila después de cada clase — `Vehiculo`,
luego `Coche`, luego las tres clases de coche, luego `Aeronave`, y por último `Flota`
y `Utils`. Verás cómo el número de errores baja en bloque cada vez.

Los `final` y el `static` que faltan **no dan error de compilación**: son decisiones de
diseño y se revisan en la defensa. Solo uno de ellos da error, y lo descubrirás en la
fase 5 cuando escribas `Utils.aPolares`.

## Qué hay dentro

```
src/flota/                  clases e interfaces del modelo
src/flota/excepciones/      las cinco excepciones del proyecto
```

Los datos de ejemplo no están en ningún fichero: son un array de cadenas dentro de
`Principal`, con once entradas —ocho vehículos correctos, una vacía y dos con errores
a propósito— y todo el programa saca sus resultados por pantalla.

Vienen **ya implementados**, para que no pierdas tiempo en código mecánico y como
ejemplo del nivel de documentación que se espera:

- `TipoCombustible`, el tipo enumerado completo, con `desdeCodigo`.
- Las cinco excepciones, con sus dos constructores.
- Las cinco interfaces y `Criterio`, completas: no hay que tocarlas.
- **Todos los captadores y delegaciones de una línea**: `getMatricula`, `getVelocidad`,
  `getOdometro`, `getPosicionX`, `getPosicionY`, `getNumeroPlazas`, `getNombre`,
  `getCapacidadPasajeros`, `estaVolando`, `getAlturaVuelo`, `litrosDisponibles`,
  `capacidadDeposito`, `getTipoCombustible`, `totalCargaBateria`, `porcentajeCarga`,
  `Bateria.porcentaje`, `Flota.getVehiculos`, `Flota.tamano`, `Deposito.getLitros`,
  `Deposito.getCapacidadLitros`, `Deposito.getTipo` y los `toString` de `Deposito` y
  `CoordenadaPolar`.

Lo que queda por escribir son **49 cuerpos de método** marcados con
`throw new UnsupportedOperationException("Pendiente: fase N")`.

## Cómo abrirlo en IntelliJ

1. *File → New → Project from Existing Sources*, elige la carpeta del esqueleto.
2. Marca `src` como carpeta de fuentes (*Sources Root*).
3. *File → Project Structure → Project*: SDK 17 o 21 y **Language level 8**.
4. La primera vez verás los errores de declaración descritos arriba. Es lo normal.

## Comprobaciones antes de cada entrega

```
javac --release 8 -encoding UTF-8 -d out -sourcepath src src/flota/*.java src/flota/excepciones/*.java
javadoc -d doc -private -author -encoding UTF-8 -charset UTF-8 -sourcepath src -subpackages flota
```

A partir de la fase 2 la primera orden no debe dar errores y la segunda no debe dar
avisos.

## Orden recomendado

| Fase | Ficheros que se tocan |
|---|---|
| 2 | **Las ocho declaraciones**, y luego `Vehiculo`, `Coche`, `Deposito`, `Bateria`, `describir()` de las cuatro clases concretas |
| 3 | `CocheCombustible`, `CocheElectrico`, `CocheHibrido`, `Aeronave` |
| 4 | `Flota.crearDesde` |
| 5 | `Utils` |
| 6 | `Flota` (resto), uso de `Criterio` |
| 7 | `Principal`, JavaDoc de todo lo escrito |
