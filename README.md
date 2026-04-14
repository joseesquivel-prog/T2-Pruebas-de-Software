# OpenCart UI Test Automation - Serenity BDD

**Alumno:** Jose Manuel Esquivel Ponce  
**Código:** i202402904  
**Email:** i202402904@cibertec.edu.pe  
**Curso:** Automatización de pruebas de interfaz de usuario

## Descripción

Proyecto de automatización de pruebas UI para la tienda OpenCart usando:
- **Serenity BDD 3.9.8**
- **Cucumber 7**
- **Patrón Screenplay**
- **Selenium WebDriver**
- **JUnit 4**

## URL bajo prueba

https://naveenautomationlabs.com/opencart/

## Estructura del proyecto

```
src/test/
├── java/com/opencart/
│   ├── CucumberTestRunner.java            # Runner principal JUnit
│   ├── screenplay/
│   │   ├── tasks/
│   │   │   ├── RegistrarseComo.java       # Tarea: llenar formulario de registro
│   │   │   ├── IniciarSesionComo.java     # Tarea: ingresar credenciales de login
│   │   │   ├── BuscarProducto.java        # Tarea: buscar producto en la tienda
│   │   │   ├── AgregarAlCarrito.java      # Tarea: buscar y agregar producto al carrito
│   │   │   └── NavegarAlCarrito.java      # Tarea: navegar a la página del carrito
│   │   ├── questions/
│   │   │   ├── ResultadosDeBusqueda.java  # Pregunta: lista de productos encontrados
│   │   │   ├── ContadorDelCarrito.java    # Pregunta: texto del contador del carrito
│   │   │   └── ProductosEnCarrito.java   # Pregunta: lista de productos en el carrito
│   │   └── ui/
│   │       ├── RegistroPage.java          # Locators de la página de registro
│   │       ├── LoginPage.java             # Locators de la página de login
│   │       ├── BusquedaPage.java          # Locators de la página de búsqueda
│   │       └── CarritoPage.java           # Locators de la página del carrito
│   └── stepdefinitions/
│       ├── CommonStepDefinitions.java     # Steps compartidos (home page, @Before)
│       ├── RegistroStepDefinitions.java   # Steps de la Pregunta 1
│       ├── LoginStepDefinitions.java      # Steps de la Pregunta 2
│       ├── BusquedaStepDefinitions.java   # Steps de la Pregunta 3
│       └── CarritoStepDefinitions.java    # Steps de la Pregunta 4
└── resources/
    ├── features/
    │   ├── registro.feature               # Escenario P1: registro de usuario
    │   ├── login.feature                  # Escenarios P2: login exitoso y fallido
    │   ├── busqueda.feature               # Escenarios P3: búsqueda de productos
    │   └── carrito.feature                # Escenarios P4: carrito de compras
    └── serenity.conf                      # Configuración de Serenity BDD
```

## Preguntas implementadas

### Pregunta 1 - Registro de usuario
- Escenario: Registro exitoso con datos válidos del alumno
- Datos: Jose Manuel Esquivel Ponce | i202402904@cibertec.edu.pe | 900780382

### Pregunta 2 - Login
- Escenario exitoso: Login con credenciales válidas → verifica nombre "Jose" en header
- Escenario fallido: Login con contraseña incorrecta → verifica mensaje de advertencia

### Pregunta 3 - Búsqueda de productos
- Escenario exitoso: Buscar "MacBook" → al menos un resultado encontrado
- Escenario fallido: Buscar "ProductoXYZ123" → mensaje de sin resultados

### Pregunta 4 - Carrito de compras
- Escenario 1: Agregar "iPhone" → contador muestra "1 item(s)"
- Escenario 2: Agregar "MacBook", navegar al carrito → verificar producto en lista

## Cómo ejecutar

### Requisitos
- Java 11+
- Maven 3.8+
- Google Chrome instalado

### Ejecución
```bash
mvn clean verify
```

### Ver reporte Serenity
```bash
# El reporte se genera en:
target/site/serenity/index.html
```

### Ejecución en modo headless
```bash
mvn clean verify -Dheadless.mode=true
```
