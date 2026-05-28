package com.saucedemo.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Página de Inventario (listado de productos) de SauceDemo.
 */
public class InventoryPage {

    public static final Target TITULO_PAGINA =
            Target.the("título de la página de productos")
                  .located(By.className("title"));

    public static final Target ICONO_CARRITO =
            Target.the("ícono del carrito")
                  .located(By.className("shopping_cart_link"));

    public static final Target CONTADOR_CARRITO =
            Target.the("contador del carrito")
                  .located(By.className("shopping_cart_badge"));

    /**
     * Target dinámico: botón "Add to cart" para un producto específico por nombre.
     *
     * @param nombreProducto nombre visible del producto en la UI
     * @return Target del botón agregar al carrito del producto
     */
    public static Target botonAgregarProducto(String nombreProducto) {
        String productoId = nombreProducto
                .toLowerCase()
                .replace(" ", "-")
                .replace("(", "")
                .replace(")", "");
        return Target.the("botón agregar al carrito de " + nombreProducto)
                     .located(By.cssSelector("[data-test='add-to-cart-" + productoId + "']"));
    }

    /**
     * Target dinámico: nombre de un producto en el listado.
     */
    public static Target nombreProducto(String nombreProducto) {
        return Target.the("nombre del producto " + nombreProducto)
                     .located(By.xpath("//div[@class='inventory_item_name' and text()='" + nombreProducto + "']"));
    }
}
