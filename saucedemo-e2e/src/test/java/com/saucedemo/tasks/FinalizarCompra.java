package com.saucedemo.tasks;

import com.saucedemo.pages.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.annotations.Subject;

/**
 * Task: Finalizar la compra haciendo clic en el botón "Finish".
 *
 * <p>Corresponde al paso final del flujo de compra, en la pantalla
 * de resumen (Checkout: Overview).</p>
 */
@Subject("finalizar la compra")
public class FinalizarCompra implements Task {

    public static FinalizarCompra confirmando() {
        return new FinalizarCompra();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(CheckoutPage.BOTON_FINALIZAR)
        );
    }
}
