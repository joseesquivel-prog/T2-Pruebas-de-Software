package com.opencart.screenplay.tasks;

import com.opencart.screenplay.ui.BusquedaPage;
import com.opencart.screenplay.ui.CarritoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AgregarAlCarrito implements Task {

    private final String nombreProducto;

    public AgregarAlCarrito(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public static AgregarAlCarrito elProducto(String nombreProducto) {
        return instrumented(AgregarAlCarrito.class, nombreProducto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(CarritoPage.HOME_URL),
                Enter.theValue(nombreProducto).into(CarritoPage.CAMPO_BUSQUEDA),
                Click.on(CarritoPage.BOTON_BUSCAR),
                WaitUntil.the(CarritoPage.BOTON_AGREGAR_AL_CARRITO, isVisible())
                         .forNoMoreThan(10).seconds(),
                Click.on(CarritoPage.BOTON_AGREGAR_AL_CARRITO),
                WaitUntil.the(CarritoPage.ALERTA_EXITO, isVisible())
                         .forNoMoreThan(10).seconds()
        );
    }
}
