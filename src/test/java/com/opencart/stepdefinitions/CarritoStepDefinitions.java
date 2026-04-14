package com.opencart.stepdefinitions;

import com.opencart.screenplay.questions.ContadorDelCarrito;
import com.opencart.screenplay.questions.ProductosEnCarrito;
import com.opencart.screenplay.tasks.AgregarAlCarrito;
import com.opencart.screenplay.tasks.NavegarAlCarrito;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import static org.junit.Assert.assertTrue;

public class CarritoStepDefinitions {

    private Actor actor() {
        return OnStage.theActorCalled("Usuario");
    }

    @When("the user adds the product {string} to the cart")
    public void theUserAddsTheProductToTheCart(String producto) {
        actor().attemptsTo(
                AgregarAlCarrito.elProducto(producto)
        );
    }

    @Then("the cart should show {string}")
    public void theCartShouldShow(String cantidadEsperada) {
        actor().should(
                seeThat(
                        ContadorDelCarrito.actual(),
                        containsString(cantidadEsperada)
                )
        );
    }

    @And("navigates to the cart")
    public void navigatesToTheCart() {
        actor().attemptsTo(
                NavegarAlCarrito.ahora()
        );
    }

    @Then("the user should see the product {string} in the cart list")
    public void theUserShouldSeeTheProductInTheCartList(String nombreProducto) {
        List<String> productosEnCarrito = ProductosEnCarrito.listados().answeredBy(actor());
        assertTrue(
                "Se esperaba ver el producto '" + nombreProducto + "' en el carrito.",
                productosEnCarrito.stream().anyMatch(p -> p.contains(nombreProducto))
        );
    }
}
