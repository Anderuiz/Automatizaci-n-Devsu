package com.saucedemo.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Página de Login de SauceDemo.
 * Define los targets (elementos UI) utilizados en el patrón Screenplay.
 */
public class LoginPage extends PageObject {

    // ─── Targets para Screenplay ───────────────────────────────────────────────

    public static final Target CAMPO_USUARIO =
            Target.the("campo de usuario")
                  .located(By.id("user-name"));

    public static final Target CAMPO_CONTRASENA =
            Target.the("campo de contraseña")
                  .located(By.id("password"));

    public static final Target BOTON_LOGIN =
            Target.the("botón de iniciar sesión")
                  .located(By.id("login-button"));

    public static final Target MENSAJE_ERROR =
            Target.the("mensaje de error")
                  .located(By.cssSelector("[data-test='error']"));

    public static final Target TITULO_PAGINA =
            Target.the("título de la página de login")
                  .located(By.className("login_logo"));
}
