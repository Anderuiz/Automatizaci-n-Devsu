# 🛒 SauceDemo E2E — Automatización con Serenity BDD + Screenplay

Proyecto de automatización de pruebas funcionales E2E (End-to-End) para el flujo de compra de [SauceDemo](https://www.saucedemo.com/), implementado con **Serenity BDD**, el patrón de diseño **Screenplay** y **Cucumber** (BDD en español).

---

## 📋 Tabla de contenidos

1. [Descripción del ejercicio](#descripción-del-ejercicio)
2. [Tecnologías utilizadas](#tecnologías-utilizadas)
3. [Requisitos previos](#requisitos-previos)
4. [Estructura del proyecto](#estructura-del-proyecto)
5. [Instalación y configuración](#instalación-y-configuración)
6. [Ejecución de las pruebas](#ejecución-de-las-pruebas)
7. [Reportes](#reportes)
8. [Patrón Screenplay explicado](#patrón-screenplay-explicado)

---

## 🎯 Descripción del ejercicio

Se automatiza el siguiente flujo de compra en **https://www.saucedemo.com/**:

| # | Paso |
|---|------|
| 1 | Autenticarse con usuario `standard_user` y contraseña `secret_sauce` |
| 2 | Agregar el producto **Sauce Labs Backpack** al carrito |
| 3 | Agregar el producto **Sauce Labs Bike Light** al carrito |
| 4 | Visualizar el carrito de compras |
| 5 | Completar el formulario de datos personales |
| 6 | Finalizar la compra |
| 7 | Verificar el mensaje de confirmación: **"Thank you for your order!"** |

---

## 🛠️ Tecnologías utilizadas

| Herramienta | Versión | Propósito |
|-------------|---------|-----------|
| **Java** | 11+ | Lenguaje de programación |
| **Maven** | 3.8+ | Gestión de dependencias y build |
| **Serenity BDD** | 4.1.20 | Framework de automatización y reportes |
| **Serenity Screenplay** | 4.1.20 | Patrón de diseño para las pruebas |
| **Cucumber** | 7.x | BDD — escenarios en lenguaje natural (español) |
| **JUnit 4/5** | 5.10.x | Motor de ejecución de pruebas |
| **Selenium WebDriver** | integrado | Interacción con el navegador |
| **WebDriverManager** | 5.6.x | Gestión automática de drivers |
| **Google Chrome** | última | Navegador de pruebas |

---

## ✅ Requisitos previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

1. **Java JDK 11 o superior**
   ```bash
   java -version
   # Debe mostrar: java version "11.x.x" o superior
   ```

2. **Apache Maven 3.8 o superior**
   ```bash
   mvn -version
   # Debe mostrar: Apache Maven 3.8.x o superior
   ```

3. **Google Chrome** (versión reciente)
   - WebDriverManager descargará el ChromeDriver compatible automáticamente.

4. **Git** (para clonar el repositorio)
   ```bash
   git --version
   ```

---

## 📁 Estructura del proyecto

```
saucedemo-e2e/
├── pom.xml                                         # Dependencias Maven
├── README.md                                       # Este archivo
├── conclusiones.txt                                # Hallazgos y conclusiones
└── src/
    └── test/
        ├── java/
        │   └── com/saucedemo/
        │       ├── pages/                          # Page Objects (Targets UI)
        │       │   ├── LoginPage.java
        │       │   ├── InventoryPage.java
        │       │   ├── CartPage.java
        │       │   └── CheckoutPage.java
        │       ├── tasks/                          # Tasks (acciones del actor)
        │       │   ├── NavigateTo.java
        │       │   ├── Login.java
        │       │   ├── AgregarProductoAlCarrito.java
        │       │   ├── VisualizarCarrito.java
        │       │   ├── ProcederAlCheckout.java
        │       │   ├── CompletarFormulario.java
        │       │   └── FinalizarCompra.java
        │       ├── questions/                      # Questions (aserciones)
        │       │   └── MensajeDeConfirmacion.java
        │       ├── runners/                        # Test Runner
        │       │   └── CompraTestRunner.java
        │       └── CompraStepDefinitions.java      # Glue de Cucumber
        └── resources/
            ├── features/
            │   └── compra_saucedemo.feature        # Escenario Gherkin (español)
            └── serenity.conf                       # Configuración de Serenity
```

---

## ⚙️ Instalación y configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/TU_USUARIO/saucedemo-e2e.git
cd saucedemo-e2e
```

### 2. Compilar el proyecto

```bash
mvn clean compile
```

### 3. Configurar el navegador (opcional)

Por defecto se usa **Chrome en modo visible**. Para ejecutar en **modo headless** (sin interfaz gráfica), edita `src/test/resources/serenity.conf`:

```properties
# Agregar o descomentar:
headless.mode=true
```

---

## ▶️ Ejecución de las pruebas

### Ejecutar todas las pruebas

```bash
mvn clean verify
```

### Ejecutar y generar reportes Serenity

```bash
mvn clean verify serenity:aggregate
```

### Ejecutar con tag específico

```bash
mvn clean verify -Dcucumber.filter.tags="@smoke"
```

### Ejecutar en modo headless (CI/CD)

```bash
mvn clean verify -Dchrome.switches="--headless,--no-sandbox,--disable-dev-shm-usage"
```

---

## 📊 Reportes

Serenity BDD genera reportes HTML completos y detallados:

### Reporte Serenity (principal)
```
target/site/serenity/index.html
```
Abre este archivo en tu navegador para ver el reporte interactivo con:
- Resumen de resultados por escenario
- Capturas de pantalla en cada paso
- Tiempos de ejecución
- Estadísticas de cobertura

### Reporte Cucumber
```
target/cucumber-reports/cucumber.html
```

### Ver el reporte automáticamente

```bash
# En Mac/Linux
open target/site/serenity/index.html

# En Windows
start target/site/serenity/index.html
```

---

## 🎭 Patrón Screenplay explicado

El **Patrón Screenplay** (también conocido como SOLID en automatización) organiza las pruebas alrededor de **Actores** que realizan **Tareas** interactuando con **Targets** (elementos UI) y hacen **Preguntas** sobre el estado del sistema.

```
Actor → realiza → Tasks → que interactúan con → Targets (Pages)
Actor → hace   → Questions → para verificar → el estado del sistema
```

### Componentes en este proyecto

| Componente | Descripción | Ejemplo |
|------------|-------------|---------|
| **Actor** | Representa al usuario | `el comprador` |
| **Task** | Acción de alto nivel | `Login`, `AgregarProductoAlCarrito` |
| **Target** | Elemento de la UI | `LoginPage.CAMPO_USUARIO` |
| **Question** | Consulta al sistema | `MensajeDeConfirmacion.mostrado()` |
| **Page** | Contenedor de Targets | `LoginPage`, `CheckoutPage` |

### Ventajas del patrón Screenplay

- ✅ **Alta cohesión** — cada clase tiene una responsabilidad clara
- ✅ **Fácil mantenimiento** — cambios en la UI se actualizan en un solo lugar
- ✅ **Legibilidad** — el código lee casi como lenguaje natural
- ✅ **Reutilización** — las Tasks se componen y reutilizan entre escenarios
- ✅ **Escalabilidad** — ideal para proyectos grandes con múltiples actores

---

## 👤 Credenciales de prueba

| Campo | Valor |
|-------|-------|
| Usuario | `standard_user` |
| Contraseña | `secret_sauce` |

> ⚠️ Estas credenciales son de prueba y están disponibles públicamente en el sitio SauceDemo.

---

## 📝 Notas adicionales

- El proyecto utiliza **WebDriverManager** para gestionar automáticamente el ChromeDriver sin configuración manual.
- Los screenshots se capturan automáticamente después de cada paso en el reporte de Serenity.
- La configuración del navegador se puede ajustar en `serenity.conf`.
- Para integración con CI/CD (Jenkins, GitHub Actions), activar el modo headless.
