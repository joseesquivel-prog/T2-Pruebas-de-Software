package com.opencart.screenplay.questions;

import com.opencart.screenplay.ui.CarritoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class ProductosEnCarrito implements Question<List<String>> {

    public static ProductosEnCarrito listados() {
        return new ProductosEnCarrito();
    }

    @Override
    public List<String> answeredBy(Actor actor) {
        List<WebElement> elementos = CarritoPage.PRODUCTOS_EN_CARRITO
                .resolveAllFor(actor);
        return elementos.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
}
