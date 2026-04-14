package com.opencart.stepdefinitions;

import com.opencart.screenplay.tasks.RegistrarseComo;
import com.opencart.screenplay.ui.RegistroPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.Text;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class RegistroStepDefinitions {

    private Actor actor() {
        return OnStage.theActorCalled("Usuario");
    }

    @Given("the user navigates to the register page")
    public void theUserNavigatesToTheRegisterPage() {
        // La navegación ocurre dentro de la tarea RegistrarseComo al llenarse el formulario
    }

    @When("the user fills the form with first name {string}, last name {string}, email {string}, phone {string} and password {string}")
    public void theUserFillsTheForm(String nombre, String apellido,
                                    String email, String telefono,
                                    String password) {
        actor().attemptsTo(
                RegistrarseComo.conDatos(nombre, apellido, email, telefono, password)
        );
    }

    @And("accepts the privacy policy")
    public void acceptsThePrivacyPolicy() {
        actor().attemptsTo(
                Click.on(RegistroPage.CHECKBOX_PRIVACIDAD)
        );
    }

    @And("clicks on continue")
    public void clicksOnContinue() {
        actor().attemptsTo(
                Click.on(RegistroPage.BOTON_CONTINUAR)
        );
    }

    @Then("the user should see the message {string}")
    public void theUserShouldSeeTheMessage(String mensajeEsperado) {
        actor().should(
                seeThat(
                        Text.of(RegistroPage.ENCABEZADO_EXITO),
                        containsString(mensajeEsperado)
                )
        );
    }
}
