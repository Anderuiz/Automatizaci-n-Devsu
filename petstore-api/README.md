# 🐾 PetStore API Tests — Karate Framework

Proyecto de automatización de pruebas de **API REST** para [PetStore Swagger](https://petstore.swagger.io/), implementado con **Karate Framework** y **JUnit 5**.

---

## 📋 Tabla de contenidos

1. [Descripción del ejercicio](#descripción-del-ejercicio)
2. [Tecnologías utilizadas](#tecnologías-utilizadas)
3. [Requisitos previos](#requisitos-previos)
4. [Estructura del proyecto](#estructura-del-proyecto)
5. [Ejecución de las pruebas](#ejecución-de-las-pruebas)
6. [Reportes](#reportes)
7. [Escenarios automatizados](#escenarios-automatizados)

---

## 🎯 Descripción del ejercicio

Se automatizaron las siguientes operaciones sobre la API REST de PetStore:

| # | Operación | Endpoint | Método |
|---|-----------|----------|--------|
| 1 | **Añadir** una mascota a la tienda | `/pet` | POST |
| 2 | **Consultar** la mascota por ID | `/pet/{petId}` | GET |
| 3 | **Actualizar** nombre y estatus a `sold` | `/pet` | PUT |
| 4 | **Consultar** mascotas por estatus `sold` | `/pet/findByStatus` | GET |

---

## 🛠️ Tecnologías utilizadas

| Herramienta | Versión | Propósito |
|-------------|---------|-----------|
| **Java** | 11+ | Lenguaje de programación |
| **Maven** | 3.8+ | Gestión de dependencias y build |
| **Karate** | 1.4.1 | Framework de pruebas de API REST |
| **JUnit 5** | 5.10.x | Motor de ejecución |

### ¿Por qué Karate?

- Sintaxis legible en Gherkin sin necesidad de step definitions Java
- Soporte nativo para JSON, XML, GraphQL y REST
- Assertions inline sin librerías adicionales (sin AssertJ, sin Hamcrest)
- Generación automática de reportes HTML
- Variables y reutilización de valores entre pasos con `def`
- Soporte para `karate.filter()` y funciones JavaScript inline

---

## ✅ Requisitos previos

1. **Java JDK 11 o superior**
   ```bash
   java -version
   ```

2. **Apache Maven 3.8 o superior**
   ```bash
   mvn -version
   ```

3. **Conexión a internet** (las pruebas consumen la API pública `petstore.swagger.io`)

---

## 📁 Estructura del proyecto

```
petstore-api/
├── pom.xml
├── README.md
├── conclusiones.txt
└── src/test/java/
    ├── karate-config.js                    ← Configuración global (baseUrl, headers)
    └── com/petstore/
        ├── petstore.feature                ← Escenarios de prueba en Gherkin/Karate
        └── PetStoreRunner.java             ← Runner JUnit 5
```

---

## ▶️ Ejecución de las pruebas

### Ejecutar todas las pruebas

```bash
mvn clean test
```

### Ejecutar un escenario específico por nombre

```bash
mvn clean test -Dkarate.options="--tags @nombre_tag"
```

### Ver salida detallada

```bash
mvn clean test -Dkarate.options="--tags ~@ignore" -e
```

---

## 📊 Reportes

Karate genera reportes automáticamente al terminar la ejecución:

### Reporte HTML (principal)
```
target/karate-reports/karate-summary.html
```

### Reporte JSON (para integraciones CI)
```
target/karate-reports/karate-summary.json
```

### Abrir el reporte

```bash
# Mac/Linux
open target/karate-reports/karate-summary.html

# Windows
start target/karate-reports/karate-summary.html
```

---

## 🧪 Escenarios automatizados

### Escenario 1 — POST /pet (Añadir mascota)

```gherkin
Given path '/pet'
And request { "name": "Firulais", "status": "available", ... }
When method POST
Then status 200
* match response.name == 'Firulais'
* match response.id == '#notnull'
```

**Entradas:** JSON con nombre, categoría, photoUrls, tags y status `available`  
**Salidas validadas:** status HTTP 200, `id` generado automáticamente, `name` y `status` correctos

---

### Escenario 2 — GET /pet/{id} (Búsqueda por ID)

```gherkin
Given path '/pet/' + createdPetId
When method GET
Then status 200
* match response.id == createdPetId
* match response.name == 'Firulais'
```

**Entradas:** ID obtenido del escenario de creación  
**Salidas validadas:** status HTTP 200, datos de la mascota coinciden con los creados

---

### Escenario 3 — PUT /pet (Actualizar nombre y estatus)

```gherkin
Given path '/pet'
And request { "id": petId, "name": "Firulais Actualizado", "status": "sold", ... }
When method PUT
Then status 200
* match response.name == 'Firulais Actualizado'
* match response.status == 'sold'
```

**Entradas:** JSON completo con el ID existente, nuevo nombre y `status: "sold"`  
**Salidas validadas:** status HTTP 200, nombre y estatus actualizados correctamente

---

### Escenario 4 — GET /pet/findByStatus?status=sold (Búsqueda por estatus)

```gherkin
Given path '/pet/findByStatus'
And param status = 'sold'
When method GET
Then status 200
* match response == '#array'
* assert allSold.length == response.length
```

**Entradas:** query param `status=sold`  
**Salidas validadas:** status HTTP 200, array no vacío, todos los elementos tienen `status: "sold"`, la mascota recién marcada como vendida aparece en los resultados

---

## 📝 Notas

- La API de PetStore es pública y compartida — los IDs son generados por el servidor y pueden variar.
- Cada escenario es **autocontenido**: crea su propia mascota para evitar dependencias entre escenarios.
- La API puede tardar unos segundos en propagar los datos (el `findByStatus` puede tener delay eventual).
