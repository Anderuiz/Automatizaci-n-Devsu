package com.saucedemo.tasks;

import com.saucedemo.pages.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.annotations.Subject;

/**
 * Task: Proceder al formulario de checkout desde el carrito.
 */
@Subject("proceder al checkout desde el carrito")
public class ProcederAlCheckout implements Task {

    public static ProcederAlCheckout desdeElCarrito() {
        return new ProcederAlCheckout();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(CartPage.BOTON_CHECKOUT)
        );
    }
}
