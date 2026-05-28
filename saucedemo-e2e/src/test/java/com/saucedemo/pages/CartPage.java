package com.saucedemo.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Página del Carrito de Compras de SauceDemo.
 */
public class CartPage {

    public static final Target TITULO_PAGINA =
            Target.the("título de la página del carrito")
                  .located(By.className("title"));

    public static final Target BOTON_CHECKOUT =
            Target.the("botón de checkout")
                  .located(By.id("checkout"));

    public static final Target BOTON_CONTINUAR_COMPRANDO =
            Target.the("botón continuar comprando")
                  .located(By.id("continue-shopping"));

    public static final Target ITEMS_EN_CARRITO =
            Target.the("ítems en el carrito")
                  .located(By.className("cart_item"));

    /**
     * Target dinámico: nombre de un ítem en el carrito.
     */
    public static Target itemEnCarrito(String nombreProducto) {
        return Target.the("ítem en carrito: " + nombreProducto)
                     .located(By.xpath("//div[@class='inventory_item_name' and text()='" + nombreProducto + "']"));
    }
}
