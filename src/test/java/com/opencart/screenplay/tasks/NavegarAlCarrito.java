package com.opencart.screenplay.tasks;

import com.opencart.screenplay.ui.CarritoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class NavegarAlCarrito implements Task {

    public static NavegarAlCarrito ahora() {
        return instrumented(NavegarAlCarrito.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(CarritoPage.CART_URL)
        );
    }
}
