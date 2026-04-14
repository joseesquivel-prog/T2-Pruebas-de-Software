package com.opencart.stepdefinitions;

import com.opencart.screenplay.tasks.IniciarSesionComo;
import com.opencart.screenplay.ui.LoginPage;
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

public class LoginStepDefinitions {

    private Actor actor() {
        return OnStage.theActorCalled("Usuario");
    }

    @Given("the user navigates to the login page")
    public void theUserNavigatesToTheLoginPage() {
        // La navegación ocurre dentro de la tarea IniciarSesionComo
    }

    @When("the user enters email {string} and password {string}")
    public void theUserEntersEmailAndPassword(String email, String password) {
        actor().attemptsTo(
                IniciarSesionComo.conCredenciales(email, password)
        );
    }

    @And("clicks on the login button")
    public void clicksOnTheLoginButton() {
        actor().attemptsTo(
                Click.on(LoginPage.BOTON_LOGIN)
        );
    }

    @Then("the user should see the name {string} in the page header")
    public void theUserShouldSeeTheNameInThePageHeader(String nombre) {
        actor().should(
                seeThat(
                        Text.of(LoginPage.NOMBRE_USUARIO_HEADER),
                        containsString(nombre)
                )
        );
    }

    @Then("the user should see the message {string}")
    public void theUserShouldSeeTheMessage(String mensajeEsperado) {
        actor().should(
                seeThat(
                        Text.of(LoginPage.MENSAJE_ERROR),
                        containsString(mensajeEsperado)
                )
        );
    }
}
