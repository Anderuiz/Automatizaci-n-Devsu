package com.saucedemo.tasks;

import com.saucedemo.pages.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.annotations.Subject;

/**
 * Task: Completar el formulario de información personal en el checkout.
 *
 * <p>Ingresa nombre, apellido y código postal, luego hace clic en "Continue".</p>
 */
@Subject("completar el formulario con los datos personales")
public class CompletarFormulario implements Task {

    private final String nombre;
    private final String apellido;
    private final String codigoPostal;

    private CompletarFormulario(String nombre, String apellido, String codigoPostal) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.codigoPostal = codigoPostal;
    }

    /**
     * Builder fluido para el formulario.
     */
    public static CompletarFormularioBuilder con() {
        return new CompletarFormularioBuilder();
    }

    /**
     * Factory method directo.
     */
    public static CompletarFormulario con(String nombre, String apellido, String codigoPostal) {
        return new CompletarFormulario(nombre, apellido, codigoPostal);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Enter.theValue(nombre).into(CheckoutPage.CAMPO_NOMBRE),
            Enter.theValue(apellido).into(CheckoutPage.CAMPO_APELLIDO),
            Enter.theValue(codigoPostal).into(CheckoutPage.CAMPO_CODIGO_POSTAL),
            Click.on(CheckoutPage.BOTON_CONTINUAR)
        );
    }

    // ─── Builder interno ──────────────────────────────────────────────────────

    public static class CompletarFormularioBuilder {
        private String nombre;
        private String apellido;
        private String codigoPostal;

        public CompletarFormularioBuilder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public CompletarFormularioBuilder apellido(String apellido) {
            this.apellido = apellido;
            return this;
        }

        public CompletarFormularioBuilder codigoPostal(String codigoPostal) {
            this.codigoPostal = codigoPostal;
            return this;
        }

        public CompletarFormulario build() {
            return new CompletarFormulario(nombre, apellido, codigoPostal);
        }
    }
}
