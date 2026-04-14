package com.opencart.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final String LOGIN_URL =
            "https://naveenautomationlabs.com/opencart/index.php?route=account/login";

    public static final Target CAMPO_EMAIL =
            Target.the("campo email de login").located(By.id("input-email"));

    public static final Target CAMPO_PASSWORD =
            Target.the("campo contraseña de login").located(By.id("input-password"));

    public static final Target BOTON_LOGIN =
            Target.the("botón de iniciar sesión")
                    .located(By.xpath("//input[@value='Login']"));

    public static final Target MENSAJE_ERROR =
            Target.the("mensaje de error de login")
                    .located(By.cssSelector(".alert.alert-danger.alert-dismissible"));

    public static final Target NOMBRE_USUARIO_HEADER =
            Target.the("nombre del usuario en el encabezado")
                    .located(By.cssSelector("#top-links .dropdown-toggle"));

    public static final Target ENLACE_MI_CUENTA =
            Target.the("enlace mi cuenta")
                    .located(By.xpath("//a[contains(@href,'account/account')]"));
}
