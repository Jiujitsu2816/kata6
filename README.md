# Kata 6 – Persistencia con SQLite


     Este README describe la versión de la rama `try3`, que debe integrarse en `master`. -->

**Rama final evaluable:** `master`

## Objetivo

Obtener películas desde una base SQLite a través de un **puerto de salida** (`MovieRepository`) y de
un **adaptador de persistencia** (`SqliteMovieRepository`), de forma que el caso de uso no conozca
SQL, conexiones ni `ResultSet`. Un segundo adaptador en memoria demuestra que el origen se puede
cambiar sin tocar el caso de uso.

## Requisitos

| Herramienta | Versión |
|---|---|
| JDK | 17 o superior |
| Maven | 3.9 o superior |
| Driver SQLite | `org.xerial:sqlite-jdbc` **3.46.0.0** (lo descarga Maven) |
| slf4j-nop | 1.7.36 (silencia el aviso de logging del driver) |

## Base de datos

El repositorio incluye `movies.db` y el script que la crea, `movies.sql`:

```sql
CREATE TABLE movies (title TEXT, year INTEGER, genre TEXT);
INSERT INTO movies VALUES ('The Matrix', 1999, 'SciFi');
INSERT INTO movies VALUES ('Inception', 2010, 'SciFi');
INSERT INTO movies VALUES ('The Godfather', 1972, 'Drama');
INSERT INTO movies VALUES ('Toy Story', 1995, 'Animation');
```

Para regenerarla:

```bash
sqlite3 movies.db ".read movies.sql"
```

la base de datos movies.db esta incluida en el repo en el repo

## Compilar y ejecutar

```bash
mvn compile exec:java -Dexec.args="sqlite SciFi"
```

Argumentos: origen (`sqlite` o `memory`, por defecto `sqlite`) y género (por defecto `SciFi`).

```text
== Origen: sqlite | Género: SciFi ==
Movie[title=The Matrix, year=1999, genre=SciFi]
Movie[title=Inception, year=2010, genre=SciFi]
```

```bash
mvn compile exec:java -Dexec.args="memory SciFi"
```

```text
== Origen: memory | Género: SciFi ==
Movie[title=The Matrix, year=1999, genre=SciFi]
Movie[title=Inception, year=2010, genre=SciFi]
```

## Estructura y clases principales

```text
src/main/java/software/ulpgc/kata6/
├── Movie.java                     Modelo de dominio (record), sin dependencias de la base de datos
├── MovieRepository.java           Puerto de salida: List<Movie> findByGenre(String genre)
├── SqliteMovieRepository.java     Adaptador SQLite: conexión, PreparedStatement, mapeo del ResultSet
├── InMemoryMovieRepository.java   Adaptador en memoria con los mismos datos
├── MovieService.java              Caso de uso: depende solo de MovieRepository
└── Main.java                      Elige el adaptador y muestra el resultado
```

- La consulta es parametrizada (`WHERE genre = ?`); el género nunca se concatena en el SQL.
- Conexión, sentencia y `ResultSet` se cierran con *try-with-resources*.
- El `ResultSet` no sale del adaptador: se convierte en `Movie` dentro de `toMovie`.
- `SQLException` se captura y se relanza como excepción propia con un mensaje claro.

## Errores controlados

| Caso | Mensaje |
|---|---|
| No existe el fichero de base de datos | `ERROR: No existe la base de datos: movies.db` |
| La tabla no existe | `ERROR: Error SQL: [SQLITE_ERROR] … (no such table: movies)` |
| Género sin resultados | `No hay películas del género Western` |



## Verificación

- Consulta contra la base incluida: ver la salida de la sección anterior.
- Base borrada o renombrada: `mv movies.db movies.bak` → `ERROR: No existe la base de datos: movies.db`.
- Comparación de adaptadores: SQLite y memoria devuelven lo mismo para `SciFi` y `Drama`.
- Pruebas automatizadas (`mvn test`): 

## Repeticiones

| Repetición | Rama / etiqueta | Variación |
|---|---|---|
| 1 | `try1` | Paquete `sofware` |
| 2 | `2` | Paquete corregido a `software` |
| 3 | `try3` | <!-- TODO: hoy solo cambia el nombre del script; introduce una variación (p. ej. filtrar por año) --> |

## Vídeo

[Vídeo explicativo](TODO) <!-- máximo 7 minutos -->

## Uso de IA

<!-- TODO: describe con honestidad cómo usaste la IA. -->
He usado la ia para el desarrollo de la kata y su pulimiento, teniendo que suarla para la corrección de los distintos errores surgidos además
de usarla como corrector de prueba para ver mis errores a la hora de desarrollar la kata.