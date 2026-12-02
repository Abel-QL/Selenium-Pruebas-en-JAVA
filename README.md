```markdown
# Sistema de Inventario - Pruebas Automatizadas E2E

Aplicación web para administrar productos hecha con Spring Boot, Angular y MySQL, acompañada de una suite de pruebas automatizadas End-to-End (E2E) implementada con Selenium, JUnit 5, ExtentReports y el patrón Page Object Model (POM).

## Tecnologías

- **Backend:** Java 17+, Spring Boot, Spring Security, Spring Data JPA, MySQL
- **Frontend:** Angular y Bootstrap
- **Pruebas E2E:** Selenium 4, JUnit 5, Maven, ExtentReports (Page Object Model)
- **Gestión y control de versiones:** Jira (Kanban), Git y GitHub

## Estructura

```text
Tarea 4 pruebas automatizadas/
├── Inventario-Backend/          # API REST (Spring Boot)
├── inventario-Frontend/         # Aplicación web (Angular)
├── Inventario-Selenium-Tests/   # Suite de pruebas E2E (Selenium + POM)
│   ├── src/test/java/zd/inventario/tests/
│   │   ├── base/                # BasePage y BaseTest (WebDriver y ExtentReports)
│   │   ├── pages/               # Page Objects (LoginPage, ProductosPage, ProductoFormPage)
│   │   └── tests/               # Casos de prueba (HU01 a HU05)
│   └── reports/                 # Reporte HTML con capturas de pantalla
└── README.md

```

## Requisitos

* JDK 17 o superior
* Node.js 18+ y Angular CLI
* MySQL 8.0+ en el puerto 3306
* Google Chrome instalado

## Cómo ejecutarlo

1. Clona el repositorio:

```bash
git clone [https://github.com/Abel-QL/Tarea-4-Pruebas-Automatizadas-Selenium.git](https://github.com/Abel-QL/Tarea-4-Pruebas-Automatizadas-Selenium.git)
cd Tarea-4-Pruebas-Automatizadas-Selenium

```

2. Crea el archivo `Inventario-Backend/src/main/resources/application-local.properties` con tus credenciales de MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/inventariosystem_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_CONTRASEÑA

```

3. Inicia el backend (queda en `http://localhost:8080`):

```bash
cd Inventario-Backend
./mvnw spring-boot:run

```

4. Inicia el frontend (queda en `http://localhost:4200`):

```bash
cd inventario-Frontend
npm install
ng serve

```

5. Con el backend y frontend activos, ejecuta la suite de pruebas automatizadas:

```bash
cd Inventario-Selenium-Tests
../Inventario-Backend/mvnw.cmd test

```

## Reporte de Pruebas

Al finalizar la ejecución, se genera el reporte interactivo con capturas de pantalla embebidas en:

```text
Inventario-Selenium-Tests/reports/reporte-ejecucion.html

```

Ábrelo directamente en Google Chrome para ver el resumen de los **12 casos de prueba** aprobados.

## Cobertura de Pruebas (Historias de Usuario)

| Historia | Descripción | Casos |
| --- | --- | --- |
| **HU-01** | Inicio de sesión y protección de rutas sin sesión | 3 |
| **HU-02** | Consulta y listado de productos autenticados | 2 |
| **HU-03** | Registro de producto, límites válidos y validaciones negativas | 3 |
| **HU-04** | Edición de producto existente y rechazo de valores inválidos | 2 |
| **HU-05** | Eliminación de producto y redirección por sesión expirada | 2 |

## Usuario por defecto

* **Usuario:** `admin`
* **Contraseña:** `admin123`

## API

| Método | Endpoint | Descripción |
| --- | --- | --- |
| POST | `/api/auth/login` | Iniciar sesión |
| GET | `/api/productos` | Listar productos |
| GET | `/api/productos/{id}` | Obtener un producto |
| POST | `/api/productos` | Crear producto |
| PUT | `/api/productos/{id}` | Actualizar producto |
| DELETE | `/api/productos/{id}` | Eliminar producto |

Las rutas de `/api/productos` requieren autenticación Basic si se prueban desde Postman.

## Validaciones

* **name:** obligatorio, máximo 50 caracteres
* **descripcion:** obligatoria, máximo 70 caracteres
* **price:** obligatorio, mayor que 0
* **stock:** obligatorio, entero mayor o igual a 0

```

```
