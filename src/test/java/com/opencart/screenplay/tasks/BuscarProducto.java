package com.opencart.screenplay.tasks;

import com.opencart.screenplay.ui.BusquedaPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class BuscarProducto implements Task {

    private final String termino;

    public BuscarProducto(String termino) {
        this.termino = termino;
    }

    public static BuscarProducto conNombre(String termino) {
        return instrumented(BuscarProducto.class, termino);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(BusquedaPage.HOME_URL),
                Enter.theValue(termino).into(BusquedaPage.CAMPO_BUSQUEDA),
                Click.on(BusquedaPage.BOTON_BUSCAR)
        );
    }
}
