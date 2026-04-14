package com.opencart.screenplay.questions;

import com.opencart.screenplay.ui.CarritoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ContadorDelCarrito implements Question<String> {

    public static ContadorDelCarrito actual() {
        return new ContadorDelCarrito();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CarritoPage.CONTADOR_CARRITO)
                .answeredBy(actor)
                .trim();
    }
}
