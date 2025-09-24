# 🏥 Aplicación Veterinaria

Aplicación **RESTful** desarrollada con **Spring Boot** para la gestión de usuarios y sus mascotas. Permite realizar operaciones **CRUD** (Crear, Leer, Actualizar, Eliminar) sobre las entidades `Usuario` y `Mascota`, respetando las siguientes **reglas de negocio**:

- **Integridad de datos**: No se puede crear una mascota sin asociarla a un usuario válido y existente.
- **Límites**: Un usuario no puede tener más de tres mascotas registradas.
- **Coherencia en cascada**: Al eliminar un usuario, todas sus mascotas asociadas también se eliminan automáticamente.

---

## 🛠️ Tecnologías y Estructura del Proyecto

**Tecnologías utilizadas:**

- **Java 17** con **Spring Boot**
- **Maven** para gestión de dependencias
- **PostgreSQL** como base de datos
- **Spring Data JPA** forma de persistir objetos Java en una base de datos de forma automática

**Estructura del proyecto:**

- **Entidades:** `Usuario`, `Mascota`
- **Repositorios:** `UsuarioRepository`, `MascotaRepository`
- **Servicios:** `UsuarioService`, `MascotaService` (lógica de negocio)
- **Controladores:** `UsuarioController`, `MascotaController` (exponen los endpoints REST)

---

## 🚀 Requisitos del Sistema

Antes de ejecutar la aplicación, asegúrate de tener instalados:

- **Java JDK 17+**
- **Maven 3.8+**
- **PostgreSQL 12+**
- **IDE opcional:** NetBeans o IntelliJ IDEA
- **Cliente REST opcional:** Postman para probar los endpoints

---

## ⚙️ Configuración y Ejecución

### 1. Configuración de la Base de Datos

1. Crear la base de datos:

```sql
CREATE DATABASE veterinary;
```

2. Si deseas, puedes usar el usuario por defecto `postgres`. Asegúrate de conocer su contraseña.

3. Configura las credenciales de la base de datos en `src/main/resources/application.properties`:

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/veterinary
   spring.datasource.username=postgres
   spring.datasource.password=tu_contraseña_postgres

   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```

La propiedad `spring.jpa.hibernate.ddl-auto=update` permite que Hibernate cree o actualice automáticamente las tablas de la base de datos según las entidades de la aplicación.

---

### 2. Compilación y Ejecución

#### A) Desde un IDE

1. Clona o descarga el proyecto.
2. Abre el proyecto en tu IDE.
3. Ejecuta **Clean and Build**, luego **Run Project**.

#### B) Desde la Consola

1. Clona el repositorio:

```bash
git clone <https://github.com/code72139/Veterinary.git>
```

2. Navega al directorio del proyecto y ejecuta:

```bash
mvn spring-boot:run
```

3. La aplicación se iniciará en `http://localhost:8080`.
   Si el puerto está ocupado, puedes cambiarlo en `application.properties`:

```properties
server.port=
```

---

## 🗺️ Endpoints de la API

### Usuarios

| Método | Ruta             | Descripción                               |
| ------ | ---------------- | ----------------------------------------- |
| POST   | `/usuarios`      | Crear un nuevo usuario                    |
| GET    | `/usuarios`      | Listar todos los usuarios                 |
| GET    | `/usuarios/{id}` | Obtener usuario por ID                    |
| PUT    | `/usuarios/{id}` | Actualizar datos de un usuario            |
| DELETE | `/usuarios/{id}` | Eliminar usuario y sus mascotas asociadas |

### Mascotas

| Método | Ruta             | Descripción                                       |
| ------ | ---------------- | ------------------------------------------------- |
| POST   | `/mascotas`      | Crear una mascota (requiere ID de usuario válido) |
| GET    | `/mascotas`      | Listar todas las mascotas                         |
| GET    | `/mascotas/{id}` | Obtener mascota por ID                            |
| PUT    | `/mascotas/{id}` | Actualizar datos de mascota (sin cambiar usuario) |
| DELETE | `/mascotas/{id}` | Eliminar mascota                                  |

---

## 📝 Notas Adicionales

- La aplicación no incluye interfaz gráfica; todas las operaciones se realizan vía API REST.
- Las reglas de negocio están implementadas en los servicios (`UsuarioService` y `MascotaService`) para garantizar integridad y coherencia de datos.
- Se recomienda usar **Postman** para probar los endpoints.
