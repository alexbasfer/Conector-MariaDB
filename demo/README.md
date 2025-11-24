# FilmAffinity - BD Viewer

Proyecto de práctica que permite visualizar y explorar la base de datos de FilmAffinity, mostrando información de películas, actores, directores, guionistas, personajes, grupos, plataformas, usuarios, precios, comentarios y valoraciones. Incluye dashboards con estadísticas agregadas.



## Tecnologías usadas

* **Java 17**
* **Spring Boot 3.5.7** (Web, Data JPA, Thymeleaf)
* **MariaDB** como base de datos
* **Maven** para gestión de dependencias
* **TailwindCSS** para diseño responsive de las vistas



## Dependencias externas

Estas dependencias están declaradas en `pom.xml`:

* `spring-boot-starter-web`
* `spring-boot-starter-data-jpa`
* `spring-boot-starter-thymeleaf`
* `mariadb-java-client`
* `spring-boot-starter-test` (solo para tests)



## Configuración de la base de datos

Asegúrate de tener **MariaDB** instalada y crear la base de datos y usuario:

```sql
CREATE DATABASE filmaffinity;
CREATE USER 'filmaffinity'@'localhost' IDENTIFIED BY '00000000';
GRANT ALL PRIVILEGES ON filmaffinity.* TO 'filmaffinity'@'localhost';
FLUSH PRIVILEGES;
```

Ajusta los datos de conexión en `application.properties`:

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/filmaffinity
spring.datasource.username=filmaffinity
spring.datasource.password=00000000
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.thymeleaf.cache=false
spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
```

> Nota: El proyecto asume que las tablas ya existen en la base de datos.



## Estructura del proyecto

* `controller/` → Controladores que gestionan rutas y modelos.
* `model/` → Clases de entidad que representan las tablas de la base de datos.
* `repository/` → Interfaces de Spring Data JPA para acceder a los datos.
* `resources/templates/` → Vistas Thymeleaf (HTML) con TailwindCSS.



## Cómo ejecutar la aplicación

1. Clonar el repositorio:

```bash
git clone <URL_DEL_REPOSITORIO>
cd filmaffinity
```

2. Compilar el proyecto con Maven:

```bash
mvn clean install
```

3. Ejecutar la aplicación:

```bash
mvn spring-boot:run
```

4. Abrir el navegador en:

```
http://localhost:8080/
```

5. Navegar a través del menú lateral para visualizar los registros de cada tabla.



## Dashboards disponibles

Desde el índice (`/`), hay acceso a **dos dashboards**:

1. **Promedio de valoraciones por película**

    * Ruta: `/promedioValoraciones`
    * Muestra cada película y su puntuación promedio basada en las valoraciones de los usuarios.

2. **Número de películas por director**

    * Ruta: `/peliculasPorDirector`
    * Muestra cada director y la cantidad de películas que ha dirigido.



## Observaciones

* Todas las vistas son independientes y se pueden abrir directamente sin usar layouts.
* Las tablas se muestran con **TailwindCSS** y están diseñadas para ser responsivas.
* Los dashboards ofrecen información resumida y estadística de las tablas.

## Uso de IA

- Se utilizó IA para acelerar la creación de los modelos y entidades en Java, generando rápidamente clases como `Actor`, `Director`, `Pelicula` y `Valoracion`.
- La IA ayudó a corregir y optimizar la sintaxis de los controladores y repositorios, evitando errores comunes de Spring Data JPA.
- Facilitó la creación de los archivos HTML con Thymeleaf y la maquetación con TailwindCSS, logrando una interfaz profesional y responsiva sin necesidad de mucho trabajo manual.
- La IA fue utilizada como asistente de desarrollo, no como sustituto del análisis de la estructura del proyecto ni del diseño de la base de datos.

