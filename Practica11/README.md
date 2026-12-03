# Práctica 11: Arreglos de Objetos, Matrices y Datos por Consola (`CentroDistribucion`)
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**
 
---
 
## Datos del alumno
 
> **Nota de privacidad:** Si publicas tu proyecto en un repositorio público de GitHub, **no es necesario que incluyas esta sección** en este archivo para proteger tu privacidad. Es suficiente con que tus datos completos estén registrados en la entrega directa de Google Classroom.
 
- **Nombre completo:** Lopez Mendez Adrian / Romero Arzate Omar
- **Número de cuenta:** 324188758 / 121006480
- **Correo institucional:** adrianlopez.31@ciencias.unam.mx / omarromeroa@ciencias.unam.mx
 
---
 
## Descripción de la práctica
 
Breve descripción de tu diseño de clases y de las pruebas implementadas.
> Se construyó un módulo para el centro de distribución de una empresa de mensajería que primero analiza las cargas semanales guardadas en una matriz `double[][]` y después convierte esa tabla en un arreglo de objetos:
>
> - **Parte 1 (`Dia` y `AnalisisCarga`):** enumeración `Dia` (de `LUNES` a `VIERNES`), cuyo `ordinal()` funciona como índice de columna, y una clase de utilería con métodos `static`: `promedio` de un `double[]` (0.0 si es `null` o está vacío), `promedios` (reutiliza `promedio` con cada fila), `totalDia` (suma una columna fila por fila, solo en las filas válidas) y `rutaMayor` (suma cada fila con un `for` anidado y regresa el índice de la de mayor carga, o -1 si no hay filas con datos).
> - **Parte 2 (`RutaReparto` y `CentroDistribucion`):** cada fila de la tabla se guarda en un objeto `RutaReparto` (clave, destino y cargas diarias) con `getClave`, `getDestino`, `getPeso(Dia)` (0.0 si el día es `null` o no está registrado), `cargaTotal`, `promedioDiario` (reutiliza `AnalisisCarga.promedio`) y `toString()`. `CentroDistribucion` recibe los arreglos paralelos, crea `new RutaReparto[cargas.length]` emparejando los índices y tiene `getNombre`, `getCantidadRutas`, `getRuta(int)` (`null` si el índice está fuera de rango), `buscarRuta(String)` (índice o -1), `totalDia(Dia)` y `rutaMayor()`, que regresa el objeto con mayor carga semanal.
> - **Parte 3 (`ReporteCentro`):** programa de consola que recibe el nombre del centro y los pesos en `args`. Si hay menos de 2 argumentos muestra cómo usarlo y termina; si no, convierte cada peso con `Double.parseDouble`, va sumando la carga total en el mismo ciclo y calcula el promedio con `AnalisisCarga.promedio`.
> - **Parte 4 (Reto):** `rutasOrdenadas()` cuenta las rutas que no son `null`, las copia a un arreglo nuevo y ordena esa copia de mayor a menor carga semanal con el método de la burbuja, así que el arreglo interno del centro conserva su orden original.
> - **Pruebas:** `PruebaDistribucion` tiene las 18 verificaciones del enunciado con `verificar(...)`. Al final está la prueba personalizada con el centro "ROLO" y cuatro rutas propias (`ROLO-01` a `ROLO-04`). Como la práctica la hicimos en equipo, el nombre junta nuestros primeros apellidos: **RO**mero y **LO**pez. Usamos cuatro rutas, y no tres como en la tabla del enunciado, para probar el reto con otro tamaño. La prueba imprime el resumen de cada ruta, el total del lunes y las rutas ordenadas por carga.
 
---
 
## Comandos para compilar, ejecutar y documentar
 
Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta:
 
### 1. Compilación
```bash
javac -d bin src/*.java
```
Para compilar todos los archivos de `src/` y guardar los `.class` en `bin/`.
 
### 2. Ejecución de pruebas (`PruebaDistribucion`) y programa por consola (`ReporteCentro`)
```bash
java -cp bin PruebaDistribucion
java -cp bin ReporteCentro
java -cp bin ReporteCentro Norte 12.0 15.5 14.0 18.5 15.0
java -cp bin ReporteCentro "Centro Sur" 39.5 39.0 47.5 42.5 47.5
```
El primero ejecuta las 18 verificaciones y la prueba personalizada. Los otros tres ejecutan el reporte sin argumentos, con los datos de Norte y con los de Centro Sur (el nombre va entre comillas porque tiene un espacio).
 
### 3. Generación de documentación Javadoc
*(Asegúrate de haber creado los comentarios Javadoc con `@param` y `@return` de todos los constructores y métodos que implementaste antes de ejecutar el comando.)*
```bash
javadoc -d doc -author -version src/*.java
```
Para generar la documentación en la carpeta `doc/`.
 
---
 
## Evidencia de ejecución
 
Copia y pega aquí la salida completa de `PruebaDistribucion` (incluyendo tus verificaciones en `[OK]` y tu prueba personalizada) y las ejecuciones de `ReporteCentro` (sin argumentos suficientes, con `Norte` y con `Centro Sur`):
 
```text
$ java -cp bin PruebaDistribucion
================================================================================
  ICC 2027-1 | VERIFICACION DE PRUEBAS: CENTRO DE DISTRIBUCION (PRACTICA 11)
================================================================================
 
>>> 1. PROBANDO ANALISIS TABULAR DE CARGAS (MATRIZ 2D):
[OK]    [1.1a] Promedios de Ruta-1 y Ruta-0
[OK]    [1.1b] Promedio de null y vacio es 0.0
[OK]    [1.2] Promedios por fila
[OK]    [1.3a] Total de martes y miercoles
[OK]    [1.3b] Total con null es 0.0
[OK]    [1.4] Ruta mayor
 
>>> 2. PROBANDO RUTAREPARTO (OBJETO PARA UNA FILA):
[OK]    [2.1a] Clave y destino
[OK]    [2.1b] Peso por dia
[OK]    [2.2a] Carga total
[OK]    [2.2b] Promedio diario
[OK]    [2.3] toString
 
>>> 3. PROBANDO CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS):
[OK]    [2.4a] Cantidad y destino
[OK]    [2.4b] Indice fuera de rango
[OK]    [2.5] Busqueda por clave
[OK]    [2.6a] Total por dia
[OK]    [2.6b] Ruta mayor
 
>>> 4. PROBANDO RETO (COPIA Y ORDENAMIENTO POR CARGA SEMANAL):
[OK]    [4.1a] Orden de mayor a menor
[OK]    [4.1b] El original no cambia
 
================================================================================
  RESUMEN FINAL: 18 de 18 pruebas exitosas.
================================================================================
 
>>> 5. PRUEBA PERSONALIZADA:
 
Centro: ROLO
ROLO-01, destino: Zacatecas, total carga: 35.0
ROLO-02, destino: Guadalajara, total carga: 65.0
ROLO-03, destino: Monterrey, total carga: 115.0
ROLO-04, destino: Puebla, total carga: 90.0
Total del lunes: 65.0
Rutas ordenadas por carga:
ROLO-03, destino: Monterrey, total carga: 115.0
ROLO-04, destino: Puebla, total carga: 90.0
ROLO-02, destino: Guadalajara, total carga: 65.0
ROLO-01, destino: Zacatecas, total carga: 35.0
 
$ java -cp bin ReporteCentro
Uso: java -cp bin ReporteCentro <nombreCentro> <peso1> [peso2 ...]
 
$ java -cp bin ReporteCentro Norte 12.0 15.5 14.0 18.5 15.0
Centro: Norte
Dias recibidos: 5
Carga total: 75.0 kg
Promedio diario: 15.0 kg
 
$ java -cp bin ReporteCentro "Centro Sur" 39.5 39.0 47.5 42.5 47.5
Centro: Centro Sur
Dias recibidos: 5
Carga total: 216.0 kg
Promedio diario: 43.2 kg
```
 
---
 
## Preguntas de reflexión
 
1. **En la Parte 1 (`AnalisisCarga`), el cálculo de promedios por ruta pudo apoyarse directamente en un método diseñado para arreglos unidimensionales (`double[]`), mientras que la suma de un día específico necesitó un ciclo explícito recorriendo ruta por ruta. Explica por qué ocurre esta diferencia según la forma en que Java representa una matriz (`double[][]`).**
   > En Java una matriz `double[][]` es un **arreglo de arreglos**: `cargas` es un arreglo en el que cada casilla guarda la referencia a un `double[]` completo, que es una fila. Por eso `cargas[1]` ya es el arreglo `{20.5, 18.0, 22.5, 19.5, 21.5}` de la Ruta-1 y se le puede mandar tal cual a `promedio(double[])`; en `promedios` solo hacemos `resultado[i] = promedio(cargas[i])`.
   >
   > Una columna, en cambio, no existe como arreglo propio: los datos del martes están repartidos en tres arreglos distintos (`cargas[0][1]`, `cargas[1][1]` y `cargas[2][1]`) y no hay ningún `double[]` que los junte. Para sumar un día hay que pasar fila por fila y tomar de cada una la casilla `dia.ordinal()`. Además, como cada fila es un arreglo independiente, puede ser `null` o más corta que las demás; por eso en `totalDia` revisamos `cargas[i] != null && columna < cargas[i].length` antes de leer la casilla.
 
2. **En la Parte 2.5 (`CentroDistribucion`), ¿tu implementación considera `"Ruta-0"` como algo diferente a `"ruta-0"`? Justifica qué ocurre con tu código en ese caso y qué pasaría si compararas cadenas usando `==` en lugar del método adecuado de `String`.**
   > Sí, las considera diferentes. En `buscarRuta` comparamos con `rutas[i].getClave().equals(clave)`, y `equals` compara las cadenas carácter por carácter distinguiendo mayúsculas de minúsculas: como `'R'` no es igual a `'r'`, `buscarRuta("ruta-0")` regresa `-1`. Nos parece correcto porque la clave es un identificador exacto; si se quisiera ignorar las mayúsculas habría que usar `equalsIgnoreCase`. Además, como `equals` se llama sobre la clave de la ruta y no sobre el parámetro, `buscarRuta(null)` también regresa `-1` sin `NullPointerException`.
   >
   > Con `==` no se compara el texto sino las referencias, es decir, si las dos variables apuntan al mismo objeto `String` en memoria. En las pruebas podría "funcionar" por casualidad, porque Java reutiliza el mismo objeto para literales iguales escritos en el código (`"Ruta-1" == "Ruta-1"` da `true`). Pero con una clave armada durante la ejecución, por ejemplo `String clave = "Ruta-" + numero;` o una que llegue desde `args`, `clave == "Ruta-1"` da `false` aunque el texto sea idéntico, y la búsqueda regresaría `-1` por error.
 
3. **Al ejecutar `ReporteCentro` desde la terminal con los datos de `Norte` y de `Centro Sur`, ¿qué efecto tiene escribir comillas alrededor de `"Centro Sur"` sobre el arreglo `String[] args` que recibe `main`, y por qué en `ReporteCentro` basta revisar `args.length` sin necesidad de verificar `args == null`?**
   > La terminal separa los argumentos por espacios. Sin comillas, `Centro Sur 39.5 ...` llega como `args = {"Centro", "Sur", "39.5", ...}`: el nombre sería solo `"Centro"` y, en la primera vuelta de nuestro ciclo de conversión (`i = 1`), `Double.parseDouble("Sur")` lanza `NumberFormatException` y el programa termina con error. Con comillas, la terminal manda `Centro Sur` como **un solo argumento** (las comillas no forman parte del texto): `args = {"Centro Sur", "39.5", "39.0", "47.5", "42.5", "47.5"}`, con `args.length == 6`, y el programa recibe bien el nombre y los 5 días.
   >
   > No hace falta revisar `args == null` porque, al ejecutar el programa con `java`, la JVM siempre crea el arreglo `args` y se lo pasa a `main`; si no se escribe ningún argumento llega un arreglo vacío (`args.length == 0`), no `null`. Por eso la condición `args.length < 2` basta para cubrir los dos casos inválidos (sin argumentos, o solo con el nombre) sin riesgo de `NullPointerException`.
 
4. **En `RutaReparto` y `CentroDistribucion` cada objeto guarda su propia información en atributos, pero ¿consideraste necesario definir atributos o crear instancias con `new` para usar `AnalisisCarga`? Explica cómo decidiste diseñar e invocar sus métodos y por qué.**
   > No. `AnalisisCarga` no representa un objeto con estado propio: todo lo que necesita le llega por parámetro (el `double[]`, la `double[][]` o el `Dia`) y solo regresa un resultado; no hay nada que guardar entre una llamada y otra. Por eso no le definimos atributos ni constructor, y todos sus métodos son de clase (`static`), igual que `CotizadorEnvio` en la P7 o `convertirAFahrenheit` en la P10. Se invocan con el nombre de la clase, sin `new`:
   >
   > - En `RutaReparto`: `promedioDiario()` regresa `AnalisisCarga.promedio(cargas)`.
   > - En `ReporteCentro`: `AnalisisCarga.promedio(pesos)` desde `main`, que también es `static`.
   >
   > Crear `new AnalisisCarga()` solo daría un objeto vacío para llamar métodos que no usan nada de él. En cambio, `RutaReparto` (clave, destino y cargas) y `CentroDistribucion` (nombre y arreglo de rutas) sí guardan información propia de cada objeto, así que sus métodos (`getPeso`, `cargaTotal`, `buscarRuta`, `rutasOrdenadas`, etc.) son de instancia.
 
---
 
## Comentarios adicionales sobre tu experiencia
 
Agrega aquí cualquier observación pertinente sobre el desarrollo de la práctica (por ejemplo: qué decisiones tomaste al diseñar tus métodos, qué partes te costaron más trabajo o dónde te atoraste).
> Las 18 verificaciones salen en `[OK]` y la prueba personalizada funciona. Lo que nos pidió más cuidado fue:
>
> - Empezar el máximo con la primera ruta que sí tiene datos (y no con 0.0): en `AnalisisCarga.rutaMayor` usamos `indiceMayor == -1` y en `CentroDistribucion.rutaMayor()` usamos `mayor == null` para que la primera ruta válida sea el primer candidato, igual que en `obtenerMaxima` de la P10.
> - En el reto, ordenar una copia: si hubiéramos escrito `RutaReparto[] copia = rutas;` solo tendríamos un alias del arreglo interno y la burbuja le cambiaría el orden al centro. Por eso primero creamos un arreglo nuevo y copiamos las rutas casilla por casilla.
> - Acordarnos de las comillas en `"Centro Sur"`, porque sin ellas `"Sur"` llega como si fuera un peso.
> - En las pruebas, comparar los resultados `double` con tolerancia (`Math.abs(a - b) < 1e-9`) y no con `==`: un número como 12.4 no se puede guardar exacto en binario, así que con otros datos la comparación exacta podría fallar aunque el cálculo esté bien (por ejemplo, `0.1 + 0.2 == 0.3` da `false` en Java).
>
