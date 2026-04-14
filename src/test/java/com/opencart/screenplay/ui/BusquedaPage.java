package com.opencart.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BusquedaPage {

    public static final String HOME_URL =
            "https://naveenautomationlabs.com/opencart/";

    public static final Target CAMPO_BUSQUEDA =
            Target.the("campo de búsqueda").located(By.name("search"));

    public static final Target BOTON_BUSCAR =
            Target.the("botón buscar")
                    .located(By.cssSelector("button.btn.btn-default.btn-lg"));

    public static final Target RESULTADOS_PRODUCTOS =
            Target.the("resultados de productos")
                    .located(By.cssSelector(".product-thumb h4 a"));

    public static final Target MENSAJE_SIN_RESULTADOS =
            Target.the("mensaje sin resultados")
                    .located(By.cssSelector("#content p"));

    public static final Target CONTENEDOR_RESULTADOS =
            Target.the("contenedor de resultados")
                    .located(By.cssSelector("#content .product-layout"));
}
