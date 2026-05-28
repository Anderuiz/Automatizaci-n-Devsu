package com.saucedemo.tasks;

import com.saucedemo.pages.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.annotations.Subject;

/**
 * Task: Visualizar el carrito de compras.
 *
 * <p>Hace clic en el ícono del carrito para navegar a la vista del carrito.</p>
 */
@Subject("visualizar el carrito de compras")
public class VisualizarCarrito implements Task {

    public static VisualizarCarrito deCompras() {
        return new VisualizarCarrito();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(InventoryPage.ICONO_CARRITO)
        );
    }
}
