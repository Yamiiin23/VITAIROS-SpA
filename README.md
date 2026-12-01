# VITAIROS-M | VITAIROS SpA

## Descripción del proyecto

VITAIROS-M es una aplicación móvil orientada al bienestar emocional y al acompañamiento psicológico. Permite registrar estados emocionales, consultar el historial personal y gestionar citas con profesionales.

La aplicación no reemplaza la atención psicológica profesional.

## Integrantes

- Nicolas Lara
- Yasmine Lodder

## Tecnologías utilizadas

- Kotlin
- Jetpack Compose
- Material Design 3
- Arquitectura MVVM
- Spring Boot
- Java 21
- Maven
- H2 Database
- Retrofit
- Room
- JUnit
- MockK
- JaCoCo
- Git y GitHub

## Funcionalidades principales

- Inicio y cierre de sesión.
- Creación de registros emocionales.
- Consulta del historial emocional.
- Edición y eliminación de registros.
- Agendamiento de citas.
- Consulta, cancelación y eliminación de citas.
- Visualización de frases inspiradoras mediante una API externa.

## Arquitectura del sistema

La aplicación utiliza una arquitectura MVVM en el frontend móvil y una arquitectura de microservicios en el backend.

La comunicación entre Android y los microservicios se realiza mediante Retrofit, utilizando solicitudes HTTP y datos en formato JSON.

### Microservicios

| Microservicio | Puerto | Base de datos |
|---|---|---|
| usuario-service | 8081 | H2 |
| registro-service | 8082 | H2 |
| cita-service | 8083 | H2 |

## Endpoints internos

### Microservicio de usuarios

| Método | Endpoint | Función |
|---|---|---|
| POST | /api/usuarios/registro | Registrar usuario |
| POST | /api/usuarios/login | Iniciar sesión |

### Microservicio de registros

| Método | Endpoint | Función |
|---|---|---|
| GET | /api/registros | Listar registros |
| GET | /api/registros/{id} | Buscar registro |
| POST | /api/registros | Crear registro |
| PUT | /api/registros/{id} | Actualizar registro |
| DELETE | /api/registros/{id} | Eliminar registro |

### Microservicio de citas

| Método | Endpoint | Función |
|---|---|---|
| GET | /api/citas | Listar citas |
| GET | /api/citas/{id} | Buscar cita |
| POST | /api/citas | Crear cita |
| PUT | /api/citas/{id} | Actualizar cita |
| DELETE | /api/citas/{id} | Eliminar cita |

## API externa

Se utiliza DummyJSON Quotes para obtener frases inspiradoras de manera dinámica mediante Retrofit.

- URL: https://dummyjson.com/quotes/random
- Método: GET
- Formato: JSON
- Autenticación: No requiere clave de acceso.

La información obtenida se muestra en la pantalla principal de la aplicación, permitiendo solicitar nuevas frases.

## Instrucciones de ejecución

### Requisitos

- Android Studio.
- IntelliJ IDEA o terminal.
- JDK 21 para los microservicios.
- Emulador de Android.
- Conexión a Internet para la API externa.

### Ejecutar el backend

Abrir tres terminales independientes desde la carpeta raíz del proyecto.

Terminal 1:

    cd backend/usuario-service
    .\mvnw.cmd spring-boot:run

Terminal 2:

    cd backend/registro-service
    .\mvnw.cmd spring-boot:run

Terminal 3:

    cd backend/cita-service
    .\mvnw.cmd spring-boot:run

### Registrar usuario de demostración

Si el usuario todavía no existe en la base de datos, ejecutar en PowerShell:

    Invoke-RestMethod -Uri "http://localhost:8081/api/usuarios/registro" -Method Post -ContentType "application/json" -Body '{"nombre":"Camila","correo":"demo@vitairos.test","password":"Demo1234"}'

### Ejecutar la aplicación móvil

1. Abrir el proyecto en Android Studio.
2. Sincronizar las dependencias de Gradle.
3. Iniciar un emulador de Android.
4. Ejecutar la aplicación mediante el botón Run.
5. Iniciar sesión con el usuario de demostración.

### Credenciales de demostración

- Correo: demo@vitairos.test
- Contraseña: Demo1234

La aplicación utiliza la dirección 10.0.2.2 para comunicarse con los microservicios desde el emulador.

## Pruebas unitarias

Se implementaron nueve pruebas unitarias utilizando JUnit y MockK para evaluar la lógica del Repository.

| Indicador | Resultado |
|---|---|
| Pruebas ejecutadas | 9 |
| Pruebas exitosas | 9 |
| Pruebas fallidas | 0 |
| Tasa de éxito | 100% |
| Cobertura de instrucciones del Repository | 90% |
| Cobertura de líneas del Repository | 97,4% |

La cobertura fue medida mediante JaCoCo, superando el mínimo del 80% requerido.

### Ejecutar las pruebas

Desde Android Studio, utilizar Execute Gradle Task con la siguiente tarea:

    :app:testDebugUnitTest

Para generar el informe de cobertura:

    :app:jacocoTestReport

## APK firmado

Se generó un APK de tipo release mediante Android Studio y una clave de firma digital.

- APK: app-release.apk
- Archivo de firma: vitairos.jks
- Configuración: app/build.gradle.kts

El APK fue instalado y probado correctamente en el emulador de Android.

Las contraseñas y la clave de firma se mantienen fuera del repositorio público por seguridad.

## Control de versiones

Se utiliza Git y GitHub para gestionar los cambios del proyecto, mediante ramas de trabajo y commits que identifican las funcionalidades implementadas.

Repositorio:

https://github.com/Yamiiin23/VITAIROS-SpA


## Limitaciones

El proyecto corresponde a un prototipo académico que utiliza datos ficticios y microservicios ejecutados localmente. No está preparado para gestionar información clínica real ni para su implementación en producción.

## Contexto académico

- Institución: Duoc UC.
- Carrera: Ingeniería en Informática.
- Asignatura: Desarrollo de Aplicaciones Móviles.
- Año: 2026.
