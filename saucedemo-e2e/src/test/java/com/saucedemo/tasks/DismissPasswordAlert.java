package com.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.annotations.Subject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import java.util.List;

/**
 * Task: Cerrar el popup del gestor de contraseñas de Chrome.
 *
 * Chrome muestra una alerta nativa ("Cambia la contraseña") porque
 * secret_sauce aparece en bases de datos de filtraciones conocidas.
 * Este Task la descarta si aparece, y no hace nada si no existe.
 */
@Subject("cerrar el popup de contraseña comprometida si aparece")
public class DismissPasswordAlert implements Task {

    public static DismissPasswordAlert ifPresent() {
        return new DismissPasswordAlert();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        try {
            // Esperar brevemente a que el popup aparezca
            Thread.sleep(1500);

            // Intentar cerrar via Shadow DOM (Chrome password manager usa shadow root)
            // Primero intentamos el botón visible en el DOM normal
            List<WebElement> dismissButtons = driver.findElements(
                By.xpath("//*[contains(text(),'Aceptar') or contains(text(),'Accept') or contains(text(),'Dismiss') or contains(text(),'No thanks')]")
            );

            for (WebElement btn : dismissButtons) {
                if (btn.isDisplayed()) {
                    btn.click();
                    Thread.sleep(500);
                    break;
                }
            }

        } catch (Exception e) {
            // Si no hay popup, continuar normalmente
        }
    }
}
