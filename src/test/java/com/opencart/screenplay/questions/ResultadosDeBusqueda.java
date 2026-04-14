package com.opencart.screenplay.questions;

import com.opencart.screenplay.ui.BusquedaPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class ResultadosDeBusqueda implements Question<List<String>> {

    public static ResultadosDeBusqueda mostrados() {
        return new ResultadosDeBusqueda();
    }

    @Override
    public List<String> answeredBy(Actor actor) {
        List<WebElement> elementos = BusquedaPage.RESULTADOS_PRODUCTOS
                .resolveAllFor(actor);
        return elementos.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
}
