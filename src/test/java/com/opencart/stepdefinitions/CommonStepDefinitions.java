package com.opencart.stepdefinitions;

import com.opencart.screenplay.ui.BusquedaPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class CommonStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the user is on the OpenCart home page")
    public void theUserIsOnTheOpenCartHomePage() {
        Actor actor = OnStage.theActorCalled("Usuario");
        actor.attemptsTo(
                Open.url(BusquedaPage.HOME_URL)
        );
    }
}
