package com.saucedemo;

import com.saucedemo.questions.MensajeDeConfirmacion;
import com.saucedemo.tasks.*;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

/**
 * Step Definitions para el flujo de compra en SauceDemo.
 * Keywords en inglés (Given/When/Then/And) para compatibilidad con Cucumber 7.
 */
public class CompraStepDefinitions {

    private static final String ACTOR = "the buyer";

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    // ─── Given ───────────────────────────────────────────────────────────────

    @Given("the user navigates to SauceDemo")
    public void theUserNavigatesToSauceDemo() {
        OnStage.theActorCalled(ACTOR)
               .attemptsTo(NavigateTo.laPaginaDeSauceDemo());
    }

    @Given("the user logs in with username {string} and password {string}")
    public void theUserLogsIn(String username, String password) {
        OnStage.theActorInTheSpotlight()
               .attemptsTo(Login.conCredenciales(username, password));
    }

    // ─── When ────────────────────────────────────────────────────────────────

    @When("the user adds product {string} to the cart")
    public void theUserAddsProductToCart(String productName) {
        OnStage.theActorInTheSpotlight()
               .attemptsTo(AgregarProductoAlCarrito.llamado(productName));
    }

    @When("the user views the shopping cart")
    public void theUserViewsTheCart() {
        OnStage.theActorInTheSpotlight()
               .attemptsTo(VisualizarCarrito.deCompras());
    }

    @When("the user proceeds to checkout")
    public void theUserProceedsToCheckout() {
        OnStage.theActorInTheSpotlight()
               .attemptsTo(ProcederAlCheckout.desdeElCarrito());
    }

    @When("the user fills the form with first name {string}, last name {string} and postal code {string}")
    public void theUserFillsTheForm(String firstName, String lastName, String postalCode) {
        OnStage.theActorInTheSpotlight()
               .attemptsTo(CompletarFormulario.con(firstName, lastName, postalCode));
    }

    @When("the user finishes the purchase")
    public void theUserFinishesThePurchase() {
        OnStage.theActorInTheSpotlight()
               .attemptsTo(FinalizarCompra.confirmando());
    }

    // ─── Then ────────────────────────────────────────────────────────────────

    @Then("the user should see the confirmation message {string}")
    public void theUserShouldSeeConfirmationMessage(String expectedMessage) {
        OnStage.theActorInTheSpotlight()
               .should(seeThat(
                   MensajeDeConfirmacion.mostrado(),
                   containsString(expectedMessage)
               ));
    }
}
