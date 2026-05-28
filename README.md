# 🤖 QA Automation — Ejercicios de Automatización

Repositorio monorepo con dos proyectos de automatización de pruebas:

| Proyecto | Tecnología | Tipo de prueba |
|----------|-----------|----------------|
| `saucedemo-e2e` | Serenity BDD + Screenplay + Cucumber | E2E (UI) |
| `petstore-api` | Karate Framework + JUnit 5 | API REST |

---

## 📁 saucedemo-e2e — Prueba E2E

Automatización del flujo completo de compra en [SauceDemo](https://www.saucedemo.com/) usando el patrón **Screenplay**.

**Flujo automatizado:**
1. Login con `standard_user`
2. Agregar dos productos al carrito
3. Visualizar el carrito
4. Completar el formulario de checkout
5. Finalizar la compra y verificar confirmación

**Ejecutar:**
```bash
cd saucedemo-e2e
mvn clean verify serenity:aggregate
# Reporte: target/site/serenity/index.html
```

Ver [saucedemo-e2e/README.md](./saucedemo-e2e/README.md) para instrucciones completas.

---

## 📁 petstore-api — Pruebas de API REST

Automatización de 4 operaciones sobre la API [PetStore Swagger](https://petstore.swagger.io/).

**Escenarios cubiertos:**
1. `POST /pet` — Añadir una mascota
2. `GET /pet/{id}` — Consultar por ID
3. `PUT /pet` — Actualizar nombre y estatus a `sold`
4. `GET /pet/findByStatus` — Buscar por estatus

**Ejecutar:**
```bash
cd petstore-api
mvn clean test
# Reporte: target/karate-reports/karate-summary.html
```

Ver [petstore-api/README.md](./petstore-api/README.md) para instrucciones completas.

---

## ✅ Requisitos previos

- Java 11+
- Maven 3.8+
- Google Chrome (solo para saucedemo-e2e)
- Conexión a internet (petstore-api consume API pública)
