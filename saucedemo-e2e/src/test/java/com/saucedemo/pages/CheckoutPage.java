package com.saucedemo.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Páginas del flujo de Checkout de SauceDemo.
 * Incluye formulario de datos, resumen y confirmación.
 */
public class CheckoutPage {

    // ─── Step One: Formulario de información personal ─────────────────────────

    public static final Target CAMPO_NOMBRE =
            Target.the("campo de nombre")
                  .located(By.id("first-name"));

    public static final Target CAMPO_APELLIDO =
            Target.the("campo de apellido")
                  .located(By.id("last-name"));

    public static final Target CAMPO_CODIGO_POSTAL =
            Target.the("campo de código postal")
                  .located(By.id("postal-code"));

    public static final Target BOTON_CONTINUAR =
            Target.the("botón continuar en formulario")
                  .located(By.id("continue"));

    public static final Target TITULO_FORMULARIO =
            Target.the("título del formulario de checkout")
                  .located(By.className("title"));

    // ─── Step Two: Resumen del pedido ─────────────────────────────────────────

    public static final Target BOTON_FINALIZAR =
            Target.the("botón finalizar compra")
                  .located(By.id("finish"));

    public static final Target PRECIO_TOTAL =
            Target.the("precio total del pedido")
                  .located(By.className("summary_total_label"));

    // ─── Step Three: Confirmación ─────────────────────────────────────────────

    public static final Target MENSAJE_CONFIRMACION =
            Target.the("mensaje de confirmación de pedido")
                  .located(By.className("complete-header"));

    public static final Target DESCRIPCION_CONFIRMACION =
            Target.the("descripción de confirmación")
                  .located(By.className("complete-text"));

    public static final Target ICONO_CONFIRMACION =
            Target.the("ícono de confirmación (pony express)")
                  .located(By.className("pony_express"));

    public static final Target BOTON_VOLVER_INICIO =
            Target.the("botón volver al inicio")
                  .located(By.id("back-to-products"));
}
