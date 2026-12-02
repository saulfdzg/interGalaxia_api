JOYFE Centro Profesional
1ª Evaluación Curso 2026-2027

# PROYECTO 1: Tu primera API REST con Spring Boot
**DESARROLLO WEB EN ENTORNO SERVIDOR**  
*Una API con dos recursos relacionados, sobre el tema que tú elijas*

| FECHA DE ENTREGA | DEFENSA | MODALIDAD | NOTA | CONTENIDOS |
| :--- | :--- | :--- | :--- | :--- |
| 14 dic 2026. 23:59 | Martes 15 dic. desde las 15:30. presencial | Individual | 60% proyecto + 40% defensa | Módulos 02 a 06 |

---

## 1 Qué vas a hacer

Vas a programar una API REST con Spring Boot, igual que la de la biblioteca que hemos construido en el módulo 06, pero con un tema elegido por ti. Tendrá dos recursos relacionados: uno principal y uno secundario que pertenece al principal, como un socio y sus préstamos. Los datos se guardan en memoria, sin base de datos.

> **★ YA TIENES CASI TODO HECHO**  
> Todo lo que te pide este proyecto está en el material del módulo 06, y el proyecto `solucion-06.06` (en `codigo-soluciones-M06.zip`) ya tiene la estructura completa: controllers, servicios, DTOs, mappers, excepciones y repositorios en memoria. Úsalo como punto de partida: cópialo, renómbralo y cambia los libros y los socios por tu tema. En el apartado 7 tienes los pasos, y en el apartado 8, qué fichero del material corresponde a cada requisito.

Lo que se evalúa es que la API funcione y que entiendas tu código. En la defensa te preguntaré por él y te pediré un cambio pequeño en directo. No hace falta añadir nada que no hayamos visto en clase.

---

## 2 Elige tu tema

El tema es libre, pero tiene que cumplir estas condiciones:

- [ ] Tiene dos recursos: uno principal y uno secundario. Cada elemento secundario pertenece a un elemento principal: guarda su id, como `teamId` en un jugador.
- [ ] El recurso principal tiene al menos 4 campos además del id, entre ellos: un texto (`String`), un número (`int` o `double`), un `enum` y una fecha (`LocalDate`) o un `boolean`.
- [ ] El recurso secundario tiene al menos 3 campos además del id y del id del principal, y entre ellos un `enum`, que es el que usarás para el filtro.
- [ ] No vale la biblioteca (libros, socios, préstamos): es el ejemplo del curso.

Algunas ideas que cumplen las condiciones:

| Principal | Secundario | Principal | Secundario |
| :--- | :--- | :--- | :--- |
| Equipo | Jugador | Restaurante | Plato |
| Plataforma | Videojuego | Cliente | Pedido |
| Artista | Álbum | Película | Reseña |
| Gimnasio | Clase dirigida | Concesionario | Coche |
| Hotel | Habitación | Entrenador Pokémon | Pokémon |
| Festival | Concierto | Protectora | Animal |

> **PUEDES PROPONER TU PROPIO TEMA**  
> No hace falta que elijas uno de la lista. Si se te ocurre otro tema que cumpla las cuatro condiciones de arriba, también vale. Si tienes dudas sobre si encaja, pregúntame cuanto antes, como muy tarde el miércoles 9 de diciembre.  
> Si vas a usar esta API en el proyecto de React, elige el mismo tema en las dos asignaturas. En el anexo A tienes lo que hay que añadir para que React pueda llamarla.

---

## 3 Ejemplo completo: equipos y jugadores

Para que veas exactamente qué se pide, este es el proyecto hecho con el tema Equipo / Jugador. Tu proyecto tiene que tener lo mismo, pero con tus recursos, tus campos y tus reglas.

### Los modelos
`model/Team.java` y `model/Player.java`

```java
// Principal: texto, número, enum y boolean (además del id)
public record Team (Long id, String name, String city, int foundedYear,
                    Division division, boolean professional) { }

// Secundario: 3 campos + un enum (position) + el id de su equipo
public record Player (Long id, String name, Position position, int shirtNumber,
                      LocalDate birthDate, Long teamId) { }
```

### Los endpoints
Son los 10 endpoints obligatorios. Los de tu proyecto serán los mismos, cambiando `teams` y `players` por tus recursos, en plural, en inglés y en minúsculas.

| # | Petición | Qué hace | Respuestas |
| :--- | :--- | :--- | :--- |
| 1 | `GET /api/v1/teams` | Lista todos los equipos | `200` (sin equipos: `[]` y `200`) |
| 2 | `GET /api/v1/teams/{id}` | Un equipo | `200` `404` si no existe |
| 3 | `POST /api/v1/teams` | Crea un equipo | `201` + Location `409` si el nombre ya existe |
| 4 | `PUT /api/v1/teams/{id}` | Reemplaza todos los datos de un equipo | `200` `404` `409` si el nombre es de otro equipo |
| 5 | `DELETE /api/v1/teams/{id}` | Borra un equipo | `204` `404` `409` si tiene jugadores |
| 6 | `GET /api/v1/teams/{id}/players` | Los jugadores de un equipo | `200` `404` si el equipo no existe |
| 7 | `GET /api/v1/players?position=FORWARD` | Lista los jugadores; el filtro es opcional (sin él, salen todos) | `200` |
| 8 | `GET /api/v1/players/{id}` | Un jugador | `200` `404` |
| 9 | `POST /api/v1/players` | Crea un jugador en un equipo (el `teamId` va en el cuerpo) | `201` + Location `404` si el equipo no existe `400` si el dorsal no está entre 1 y 99 |
| 10 | `DELETE /api/v1/players/{id}` | Borra un jugador | `204` `404` |

> **PETICIÓN Y RESPUESTA DEL ENDPOINT 9**
> 
> `POST http://localhost:8080/api/v1/players`
> ```json
> { "name": "Hugo Pardo", "position": "DEFENDER", "shirtNumber": 3,
> "birthDate": "2005-04-18", "teamId": 4 }
> ```
> 
> **Respuesta:** `201 Created`  
> `Location: http://localhost:8080/api/v1/players/9`
> ```json
> { "id": 9, "name": "Hugo Pardo", "position": "DEFENDER", "shirtNumber": 3,
> "birthDate": "2005-04-18", "teamId": 4, "teamName": "CD Parla Sur" }
> ```
> Fíjate en que el `id` no se envía: lo genera el repositorio. Además, la respuesta añade el nombre del equipo, que no está en el modelo `Player`: para eso sirven los DTOs (`06.04`).

---

## 4 Requisitos obligatorios

Con todos estos requisitos bien hechos se llega a un 9. El punto que falta es para las ampliaciones del apartado 5.

### La API
- [ ] Los 10 endpoints del apartado 3, adaptados a tu tema, con las rutas `/api/v1/<recurso-en-plural>`.
- [ ] Cada endpoint devuelve los códigos de estado de la tabla: `200`, `201` con la cabecera `Location`, `204`, `400`, `404` y `409`.
- [ ] El endpoint 7 tiene un filtro opcional con `@RequestParam(required = false)` sobre el `enum` del recurso secundario.

### Reglas del negocio y errores
Elige tus reglas según tu tema. Como mínimo, tiene que haber:
- [ ] `404` cuando se pide, modifica o borra un recurso que no existe, y cuando se crea un secundario con un id de principal que no existe.
- [ ] `409` en dos casos: al crear o modificar un principal con un dato que no se puede repetir (nombre, código, email...) y al borrar un principal que todavía tiene secundarios.
- [ ] `400` en al menos una regla propia al crear un secundario: un número fuera de rango, una fecha futura, un precio negativo...
- [ ] Cada error se lanza desde el servicio como una excepción de dominio con `@ResponseStatus`, como `MemberNotFoundException` o `MemberHasLoansException` (`06.05`).

### El código
- [ ] **Capas:** el controller solo usa el servicio, y el servicio usa los repositorios y los mappers. El controller nunca usa un repositorio.
- [ ] **DTOs con `record`:** un `...Request` y un `...Response` por recurso. El API nunca recibe ni devuelve los modelos.
- [ ] **Mappers (`@Component`)** que convierten entre modelo y DTO, uno por recurso.
- [ ] **Patrón Repository:** una interfaz por recurso que extiende `Repository<T, ID>`, y su implementación `InMemory...Repository` con `ConcurrentHashMap`, `AtomicLong` y `nextId()`.
- [ ] **Datos de ejemplo** que se cargan al arrancar: al menos 5 principales y 8 secundarios, con algún principal sin secundarios, para poder probar el borrado con `204`.
- [ ] **Convenciones del curso:** paquete `com.joyfe.<tuproyecto>` con `controller`, `service`, `repository`, `dto`, `model`, `mapper` y `exception`; código en inglés y mensajes en español; inyección por constructor (sin `@Autowired` en campos) y sin Lombok.

### La entrega
- [ ] Arranca con `./mvnw spring-boot:run` (en PowerShell, `.\mvnw.cmd spring-boot:run`) sin tocar nada.
- [ ] `README.md` con la plantilla del apartado 10.
- [ ] Carpeta `bruno/` con una petición por cada respuesta de la tabla, también las de error (apartado 9).
- [ ] Repositorio Git con al menos 5 commits repartidos en el tiempo, con mensajes que digan qué se hizo.

---

## 5 Ampliaciones (opcionales, hasta 1 punto)

Solo cuentan si los requisitos obligatorios funcionan. Puedes hacer las que quieras, pero como mucho suman 1 punto.

| Ampliación | Ejemplo | Puntos |
| :--- | :--- | :--- |
| PATCH que cambia solo un campo de estado | `PATCH /api/v1/players/{id}` con `{"status": "INJURED"}`, como el PATCH de préstamos de `06.06` | 0,5 |
| Endpoint de resumen calculado con Streams | `GET /api/v1/teams/{id}/stats` → nº de jugadores, cuántos por posición, edad media... | 0,5 |
| PUT del recurso secundario | `PUT /api/v1/players/{id}`, con sus `404` y `400` | 0,25 |
| Dos filtros opcionales combinados | `GET /api/v1/players?position=FORWARD&teamId=1`; funcionan por separado y juntos | 0,25 |

---

## 6 Lo que NO tienes que hacer

Lo siguiente se verá en los módulos 07 a 10. No se pide y no suma nota; si lo usas, en la defensa tendrás que explicarlo igual que el resto:

* Bean Validation (`@Valid`, `@NotBlank` ...): las reglas de `400` se comprueban a mano en el servicio.
* `@RestControllerAdvice` ni `ProblemDetail`: el cuerpo de error es el de Spring Boot.
* Swagger / OpenAPI ni tests.
* Base de datos: todo está en memoria y se pierde al reiniciar. Es lo normal.

---

## 7 Cómo empezar, paso a paso

1. Copia la carpeta `solucion-06.06` de `codigo-soluciones-M06.zip` a una carpeta nueva, por ejemplo `P1-league-api`. Ábrela en IntelliJ con **File → Open** y comprueba que arranca antes de cambiar nada.
2. Crea el repositorio Git y haz el primer commit: `git init`, `git add` y `git commit -m "Proyecto base a partir de la solución 06.06"`.
3. Renombra el paquete `com.joyfe.library` con **clic derecho → Refactor → Rename**, y cambia en `pom.xml` el `artifactId` y el `name`, y en `application.yml`, el `spring.application.name`. **Commit.**
4. **Recurso principal:** transforma `Member` en tu principal, con modelo, DTOs, mapper, repositorio, servicio y controller, y completa los endpoints 1 a 5. Prueba cada uno con Bruno según lo terminas. **Commit.**
5. **Recurso secundario:** transforma `Loan` (o `Book`) en tu secundario y haz los endpoints 6 a 10. **Commit.**
6. **Borra lo que sobre:** libros, préstamos, multas, `LibraryProperties`, `HelloController`... Deja solo tus dos recursos. Si al borrar algo deja de compilar, sigue el error hasta la clase que lo usa. **Commit.**
7. **Datos de ejemplo:** cambia `SampleData` o `DataLoader` para que cargue tus 5 principales y 8 secundarios. **Commit.**
8. Termina la colección Bruno y el README, comprueba la lista del apartado 12, haz el último commit y entrega.

> **USAR EL CÓDIGO DEL MATERIAL ESTÁ BIEN. COPIAR SIN ENTENDER, NO**  
> Puedes reutilizar todo el código del material y de las prácticas. Si usas IA, también está permitido. Pero en la defensa tienes que poder explicar cada línea de tu proyecto y modificarlo en directo.  
> Si algo de lo que has copiado no lo entiendes, repasa la sección del material o pregúntame antes de entregar.

---

## 8 Dónde está cada cosa en el material

| Para hacer... | Sección | Mira en solucion-06.06 |
| :--- | :--- | :--- |
| Un `@RestController` con GET de lista y por id | 06.01 06.02 | `MemberController`: `findAll`, `findById` |
| Un filtro opcional con `@RequestParam` | 06.02 | `MemberController.findAll(type)` y `MemberService.findAll` |
| Un subrecurso `/{id}/...` | 06.02 | `MemberController.loans` → `/members/{id}/loans` |
| POST con `201` y `Location` | 06.03 | `MemberController.create` (`ServletUriComponentsBuilder`) |
| PUT y DELETE con `204` | 06.03 06.05 | `BookController`: `replace` y `delete` |
| DTOs con `record` y su mapper | 06.04 | Paquetes `dto` y `mapper` |
| Lógica en el servicio y controller sin repositorio | 06.05 | `MemberService`, `BookService` |
| Excepciones con `404`, `409` y `400` | 06.05 06.06 | Paquete `exception`: `MemberNotFoundException` (404), `MemberHasLoansException` y `BookAlreadyExistsException` (409). Para el 400, haz una igual con `HttpStatus.BAD_REQUEST` |
| Crear un secundario comprobando que existe el principal | 06.05 06.06 | `LoanController.create` y `LoanDesk.checkout` |
| Repositorio en memoria con `nextId()` | 06.06 | `InMemoryMemberRepository`, `InMemoryLoanRepository` |
| Datos de ejemplo al arrancar | 06.01 06.06 | `DataLoader` y `SampleData` |
| Bruno y curl | 02.05 | Carpeta `requests/` y los ficheros `salida-*.txt` |

Si en tu copia del material algún método tiene otro nombre, busca el endpoint por su ruta: **Edit → Find → Find in Files** con `"/{id}"`.

---

## 9 La colección Bruno

En la defensa empezarás enseñando tu API desde Bruno, así que la colección tiene que estar dentro del proyecto:

1. Crea la colección en Bruno con **Create Collection**. Como nombre, el de tu proyecto; como ubicación, la carpeta del proyecto (donde está `pom.xml`), y como nombre de carpeta, `bruno`. Si ves `bruno/` junto a `pom.xml`, vas bien.
2. Crea una petición por cada respuesta de tu tabla de endpoints. Ponles nombres que digan qué esperas, por ejemplo `03 POST team 201` y `03b POST team repetido 409`. El número del principio las mantiene en orden.
3. Ejecútalas en orden con la aplicación recién arrancada y comprueba cada código. Si tienes que reiniciar la aplicación, los datos vuelven a ser los de ejemplo.
4. Haz commit de la carpeta `bruno/`: Bruno guarda cada petición como un fichero de texto.

---

## 10 El README

Crea `README.md` en la raíz del proyecto con este contenido, rellenado:

```markdown
# Nombre de tu API
Autor/a: Nombre Apellido · 2º DAW · DWES Proyecto 1

## Tema
Qué representa tu API en 2-3 líneas. Recurso principal y secundario y cómo se relacionan.

## Cómo arrancarla
./mvnw spring-boot:run (en PowerShell: .\mvnw.cmd spring-boot:run)
La API queda en http://localhost:8080. Los datos de ejemplo se cargan al arrancar.

## Endpoints
| Método | Ruta | Qué hace | Respuestas |
| :--- | :--- | :--- | :--- |
| GET | /api/v1/... | | 200 |
(los 10 obligatorios y tus ampliaciones)

## Reglas de negocio
- 409 cuando ...
- 400 cuando ...

## Ampliaciones hechas
(o "Ninguna")

## Decisiones
Algo que hayas decidido tú y por qué (opcional, pero ayuda en la defensa).
```

---

## 11 Qué y cómo se entrega

| | |
| :--- | :--- |
| **Dónde** | Tarea «Proyecto 1» de Google Classroom, hasta el lunes 14 de diciembre a las 23:59. |
| **Qué** | Un ZIP llamado `P1_ApellidoNombre.zip` con la carpeta del proyecto. |
| **Tiene que llevar** | El código, `pom.xml`, `mvnw`, `mvnw.cmd`, `.mvn/`, `README.md`, `bruno/` y la carpeta `.git` (para ver tu historial de commits). |
| **No tiene que llevar** | La carpeta `target/` (bórrala o ejecuta `./mvnw clean` antes) ni las carpetas del IDE (`.idea/`, `.vscode/`). |

En Windows, `.git` es una carpeta oculta: actívala en el Explorador con **Vista → Mostrar → Elementos ocultos** y comprueba que está dentro del ZIP.

---

## 12 Cómo se evalúa

| Proyecto (60%) | Puntos | Defensa (40%) | Puntos |
| :--- | :--- | :--- | :--- |
| Recurso principal: endpoints 1-5 | 2 | Arranque y demo con Bruno | 1,5 |
| Recurso secundario y subrecurso: 6, 8, 9, 10 | 1,5 | Preguntas: conoces tu código | 2,5 |
| Filtro opcional: 7 | 0,5 | Preguntas: entiendes cómo funciona | 2,5 |
| Reglas del negocio y errores | 1 | Modificación en vivo | 3,5 |
| Arquitectura en capas | 1 | | |
| DTOs y mappers | 1 | | |
| Patrón Repository y datos de ejemplo | 1 | | |
| Entrega: README, Bruno, Git | 1 | | |
| Ampliaciones | 1 | | |
| **Total** | **10** | **Total** | **10** |

Los criterios detallados de cada bloque están en la rúbrica del proyecto y en la rúbrica de la defensa.

> **IMPORTANTE**
> * Nota del proyecto $= 60\%$ proyecto $+ 40\%$ defensa, y es la nota de la 1ª evaluación.
> * Si el proyecto no arranca con `mvnw spring-boot:run`, la parte del proyecto vale como máximo 3.
> * En la defensa hay que sacar al menos un 4 para hacer media. Con menos, no queda demostrado que el proyecto sea tuyo y lo entiendas: el proyecto queda suspenso, con un 4 como máximo.
> * La defensa es presencial para todos, también para quienes seguís el curso online: 10 minutos por persona, con tu portátil y el proyecto ya abierto. El orden se publicará en Classroom.

### La defensa, en 10 minutos
1. **Arranque y demo (1-2 min):** arrancas la API y lanzas desde Bruno las peticiones que te pida, incluidos los errores.
2. **Preguntas (4-5 min):** sobre tu código. Por ejemplo: dónde se genera el id, qué camino sigue una petición hasta que sale el JSON, por qué devuelves un 201 con Location, por qué el controller no usa el repositorio...
3. **Modificación en vivo (3-4 min):** un cambio pequeño, como añadir un campo, un filtro o una regla nueva con su código de error, y probarlo en Bruno.

---

## 13 Antes de entregar, comprueba

- [ ] Con la aplicación recién arrancada, todas las peticiones de Bruno dan el código que pone su nombre.
- [ ] `GET` de un id que no existe → `404`. `POST` → `201` con la cabecera `Location`. `DELETE` → `204` sin cuerpo.
- [ ] Ninguna respuesta tiene campos que no estén en un `...Response`.
- [ ] Ningún controller tiene un repositorio en su constructor.
- [ ] No quedan clases de la biblioteca (busca `Book`, `Member` y `Loan` con **Find in Files**).
- [ ] `git log --oneline` muestra al menos 5 commits.
- [ ] El ZIP tiene `.git`, `bruno/` y `README.md`, y no tiene `target/`. Para comprobarlo, descomprímelo en otra carpeta y arráncalo desde ahí.

---

## Anexo A. Si vas a usar la API desde React

El navegador bloquea las peticiones de una página (React con Vite, en `http://localhost:5173`) a otro origen (tu API, en `http://localhost:8080`) salvo que la API lo permita. Esto se llama CORS y lo veremos en `11.05`. Por ahora, añade esta clase tal cual en el paquete `config`:

`config/CorsConfig.java`

```java
package com.joyfe.tuproyecto.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Solo si vas a llamar a esta API desde React (Vite usa el puerto 5173).
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:5173")
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE")
                .exposedHeaders("Location");
    }
}
```

* Cambia `tuproyecto` por el nombre de tu paquete. Si tu React usa otro puerto, cámbialo en `allowedOrigins`.
* Esta clase no puntúa y no se pregunta en la defensa.
* Si en la consola del navegador ves `blocked by CORS policy`, revisa que la clase está en un subpaquete de tu paquete raíz y que has reiniciado la API.
* Recuerda que los datos están en memoria: cada vez que reinicias la API, React vuelve a ver los datos de ejemplo.

---

## Anexo B. Errores frecuentes

| Lo que ves | Causa | Solución |
| :--- | :--- | :--- |
| `500` en vez de `404` al pedir un id que no existe | Usas `.get()` sobre el `Optional`, o la excepción no tiene `@ResponseStatus` | `.orElseThrow(() -> new XNotFoundException(id))` y `@ResponseStatus(HttpStatus.NOT_FOUND)` en la excepción |
| Un `400` sin hacer nada malo al filtrar | El valor del filtro no coincide con ningún valor del `enum` (las mayúsculas cuentan) | Usa el nombre exacto: `?position=FORWARD` |
| `415 Unsupported Media Type` en un POST | Falta la cabecera `Content-Type: application/json` | En Bruno, elige **Body → JSON** |
| Los campos llegan a `null` o a `0` | Los nombres del JSON no coinciden con los del `record` | Copia los nombres exactos del `...Request` |
| Un alta borra a otro recurso que ya existía | El id se calcula con `count() + 1` | Usa `nextId()` con `AtomicLong` (`06.06`) |
| `required a single bean, but 2 were found` | Te ha quedado una implementación de más de la misma interfaz | Borra la que sobra (`05.02`) |
| `Port 8080 was already in use` | Tienes otro proyecto arrancado | Páralo antes con el botón rojo o con `Ctrl+C` |

---
*JOYFE Centro Profesional · 2º DAW · Desarrollo Web en Entorno Servidor · Proyecto 1: API REST con Spring Boot*