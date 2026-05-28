package com.saucedemo.questions;

import com.saucedemo.pages.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.annotations.Subject;
import net.serenitybdd.screenplay.questions.Text;

/**
 * Question: Obtener el texto del mensaje de confirmación de pedido.
 *
 * <p>En el patrón Screenplay, una {@link Question} permite que el actor
 * consulte el estado del sistema (la UI) para hacer aserciones.</p>
 */
@Subject("el mensaje de confirmación del pedido")
public class MensajeDeConfirmacion implements Question<String> {

    public static MensajeDeConfirmacion mostrado() {
        return new MensajeDeConfirmacion();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CheckoutPage.MENSAJE_CONFIRMACION)
                   .answeredBy(actor);
    }
}
