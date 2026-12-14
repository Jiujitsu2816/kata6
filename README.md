# Kata 6 – Persistencia con SQLite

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
| JUnit | 5.10.2 (tests) |

## Base de datos

La base `movies.db` está incluida en el repositorio. Se crea con el script `movies.sql`:

```sql
DROP TABLE IF EXISTS movies;
CREATE TABLE movies (title TEXT, year INTEGER, genre TEXT);
INSERT INTO movies VALUES ('The Matrix', 1999, 'SciFi');
INSERT INTO movies VALUES ('Inception', 2010, 'SciFi');
INSERT INTO movies VALUES ('The Godfather', 1972, 'Drama');
INSERT INTO movies VALUES ('Toy Story', 1995, 'Animation');
```

Para regenerarla (funciona también en PowerShell):

```bash
sqlite3 movies.db ".read movies.sql"
```

## Compilar y ejecutar

```bash
mvn compile exec:java
```

Argumentos: origen (`sqlite` o `memory`, por defecto `sqlite`) y año (por defecto `2000`).
Muestra las películas estrenadas después de ese año.

```text
== Origen: sqlite | Posteriores a: 2000 ==
Movie[title=Inception, year=2010, genre=SciFi]
```

```bash
mvn compile exec:java -Dexec.args="memory 2000"
```

```text
== Origen: memory | Posteriores a: 2000 ==
Movie[title=Inception, year=2010, genre=SciFi]
```

```bash
mvn compile exec:java -Dexec.args="sqlite 1990"
```

```text
== Origen: sqlite | Posteriores a: 1990 ==
Movie[title=The Matrix, year=1999, genre=SciFi]
Movie[title=Inception, year=2010, genre=SciFi]
Movie[title=Toy Story, year=1995, genre=Animation]
```

## Estructura y clases principales

```text
src/main/java/software/ulpgc/kata6/
├── Movie.java                     Modelo de dominio (record), sin dependencias de la base de datos
├── MovieRepository.java           Puerto de salida: findByGenre(String) y findReleasedAfter(int)
├── SqliteMovieRepository.java     Adaptador SQLite: conexión, PreparedStatement, mapeo del ResultSet
├── InMemoryMovieRepository.java   Adaptador en memoria con los mismos datos
├── MovieService.java              Caso de uso: depende solo de MovieRepository
├── RepositoryException.java       Excepción propia para errores de persistencia
└── Main.java                      Elige el adaptador y muestra el resultado

src/test/java/software/ulpgc/kata6/
├── MovieRepositoryContract.java      Tests comunes que deben cumplir todos los adaptadores
├── SqliteMovieRepositoryTest.java    Contrato contra SQLite + error de base inexistente
└── InMemoryMovieRepositoryTest.java  Contrato contra el adaptador en memoria
```

- Las consultas son parametrizadas (`WHERE genre = ?`, `WHERE year > ?`); nunca se concatenan datos en el SQL.
- Conexión, sentencia y `ResultSet` se cierran con *try-with-resources*.
- El `ResultSet` no sale del adaptador: se convierte en `Movie` dentro de `toMovie`.
- `SQLException` se captura y se relanza como `RepositoryException` con un mensaje claro.
- Para cambiar SQLite por otro almacenamiento basta con crear otro adaptador que implemente
  `MovieRepository` y cambiar una línea en `Main`.

## Errores controlados

| Caso | Mensaje |
|---|---|
| No existe el fichero de base de datos | `ERROR: No existe la base de datos: movies.db` |
| La tabla no existe | `ERROR: Error SQL: [SQLITE_ERROR] … (no such table: movies)` |
| Año no numérico | `ERROR: el año debe ser un número: abc` |
| Sin resultados | `No hay películas posteriores a 2020` |

## Verificación

- **Consulta contra la base incluida:** ver las salidas de la sección *Compilar y ejecutar*.
- **Base borrada o renombrada:** al renombrar `movies.db` a `movies.bak` y ejecutar →
  `ERROR: No existe la base de datos: movies.db`.
- **Comparación de adaptadores:** SQLite y memoria devuelven el mismo resultado (ver salidas arriba).
- **Pruebas automatizadas:** `mvn test` ejecuta el mismo contrato contra los dos adaptadores
  (películas de ciencia ficción, género sin películas, películas posteriores a 2000) y comprueba
  el error con una base inexistente.

```text
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

## Repeticiones

| Repetición | Etiqueta | Variación |
|---|---|---|
| 1 | `rep1` (rama `try1`) | Primera versión: puerto, adaptador SQLite y adaptador en memoria (paquete `sofware`) |
| 2 | `rep2` (rama `2`) | Misma solución con el paquete corregido a `software` |
| 3 | `rep3` (rama `try3`) | `DROP TABLE IF EXISTS` en el script y género pasado por argumento |
| 4 | `rep4` (`master`) | Nueva consulta parametrizada `findReleasedAfter(int year)`, excepción propia y tests de contrato |

## Vídeo

[Vídeo explicativo (máximo 7 minutos)](PEGA_AQUI_EL_ENLACE)

## Uso de IA

He usado la IA para el desarrollo de la kata y su pulido: para corregir los distintos errores
que fueron surgiendo y como revisor para detectar mis fallos durante el desarrollo.