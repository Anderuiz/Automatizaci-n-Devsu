package com.saucedemo.tasks;

import com.saucedemo.pages.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.annotations.Subject;

/**
 * Task: Agregar un producto al carrito de compras.
 *
 * <p>Hace clic en el botón "Add to cart" del producto indicado
 * en la página de inventario.</p>
 */
@Subject("agregar '#nombreProducto' al carrito")
public class AgregarProductoAlCarrito implements Task {

    private final String nombreProducto;

    private AgregarProductoAlCarrito(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    /**
     * Factory method.
     *
     * @param nombreProducto nombre del producto tal como aparece en la UI
     * @return instancia configurada del task
     */
    public static AgregarProductoAlCarrito llamado(String nombreProducto) {
        return new AgregarProductoAlCarrito(nombreProducto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(InventoryPage.botonAgregarProducto(nombreProducto))
        );
    }
}
