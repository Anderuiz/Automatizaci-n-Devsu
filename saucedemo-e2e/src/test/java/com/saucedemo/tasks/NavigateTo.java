package com.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.annotations.Subject;

/**
 * Task: Navegar a la página de SauceDemo.
 *
 * <p>En el patrón Screenplay, un {@link Task} representa una acción de alto nivel
 * que realiza un actor para alcanzar su objetivo.</p>
 */
@Subject("navegar a la página de SauceDemo")
public class NavigateTo implements Task {

    private static final String SAUCEDEMO_URL = "https://www.saucedemo.com/";

    public static NavigateTo laPaginaDeSauceDemo() {
        return new NavigateTo();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Open.url(SAUCEDEMO_URL)
        );
    }
}
