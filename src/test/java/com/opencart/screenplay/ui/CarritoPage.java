package com.opencart.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoPage {

    public static final String HOME_URL =
            "https://naveenautomationlabs.com/opencart/";

    public static final String CART_URL =
            "https://naveenautomationlabs.com/opencart/index.php?route=checkout/cart";

    public static final Target CAMPO_BUSQUEDA =
            Target.the("campo de búsqueda").located(By.name("search"));

    public static final Target BOTON_BUSCAR =
            Target.the("botón buscar")
                    .located(By.cssSelector("button.btn.btn-default.btn-lg"));

    public static final Target BOTON_AGREGAR_AL_CARRITO =
            Target.the("botón agregar al carrito")
                    .located(By.cssSelector("button[onclick*='cart.add']"));

    public static final Target CONTADOR_CARRITO =
            Target.the("contador del carrito")
                    .located(By.cssSelector("#cart-total"));

    public static final Target BOTON_CARRITO =
            Target.the("botón del carrito")
                    .located(By.cssSelector("#cart > button"));

    public static final Target PRODUCTOS_EN_CARRITO =
            Target.the("productos en el carrito")
                    .located(By.cssSelector(".table-responsive tbody tr td:nth-child(2) a"));

    public static final Target BOTON_VER_CARRITO =
            Target.the("botón ver carrito")
                    .located(By.xpath("//a[contains(@href,'route=checkout/cart')]"));

    public static final Target ALERTA_EXITO =
            Target.the("alerta de éxito")
                    .located(By.cssSelector(".alert.alert-success"));
}
