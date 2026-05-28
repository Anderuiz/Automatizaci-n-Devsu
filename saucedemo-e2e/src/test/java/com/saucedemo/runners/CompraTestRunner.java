package com.saucedemo.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;

/**
 * Runner principal de la suite de pruebas E2E.
 *
 * <p>Usa {@link CucumberWithSerenity} para integrar Cucumber con
 * Serenity BDD y generar reportes enriquecidos.</p>
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features  = "src/test/resources/features",
        glue      = "com.saucedemo",
        tags      = "@compra_exitosa",
        plugin    = {
            "pretty",
            "html:target/cucumber-reports/cucumber.html",
            "json:target/cucumber-reports/cucumber.json"
        },
        monochrome = true,
        publish    = false
)
public class CompraTestRunner {
    // Clase vacía — la configuración está en las anotaciones
}
