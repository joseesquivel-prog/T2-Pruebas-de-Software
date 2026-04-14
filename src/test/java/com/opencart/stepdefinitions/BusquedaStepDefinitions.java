package com.opencart.stepdefinitions;

import com.opencart.screenplay.questions.ResultadosDeBusqueda;
import com.opencart.screenplay.tasks.BuscarProducto;
import com.opencart.screenplay.ui.BusquedaPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.Text;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import static org.junit.Assert.assertTrue;

public class BusquedaStepDefinitions {

    private Actor actor() {
        return OnStage.theActorCalled("Usuario");
    }

    @When("the user searches for the product {string}")
    public void theUserSearchesForTheProduct(String producto) {
        actor().attemptsTo(
                BuscarProducto.conNombre(producto)
        );
    }

    @Then("the user should see at least one result with the name {string}")
    public void theUserShouldSeeAtLeastOneResultWithTheName(String nombreProducto) {
        List<String> resultados = ResultadosDeBusqueda.mostrados().answeredBy(actor());
        assertTrue(
                "Se esperaba encontrar al menos un resultado con: " + nombreProducto,
                resultados.stream().anyMatch(r -> r.contains(nombreProducto))
        );
    }

    @Then("the user should see the message {string}")
    public void theUserShouldSeeTheMessage(String mensajeEsperado) {
        actor().should(
                seeThat(
                        Text.of(BusquedaPage.MENSAJE_SIN_RESULTADOS),
                        containsString(mensajeEsperado)
                )
        );
    }
}
