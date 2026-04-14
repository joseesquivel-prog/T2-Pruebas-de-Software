package com.opencart.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegistroPage {

    public static final String REGISTER_URL =
            "https://naveenautomationlabs.com/opencart/index.php?route=account/register";

    public static final Target CAMPO_NOMBRE =
            Target.the("campo nombre").located(By.id("input-firstname"));

    public static final Target CAMPO_APELLIDO =
            Target.the("campo apellido").located(By.id("input-lastname"));

    public static final Target CAMPO_EMAIL =
            Target.the("campo email").located(By.id("input-email"));

    public static final Target CAMPO_TELEFONO =
            Target.the("campo teléfono").located(By.id("input-telephone"));

    public static final Target CAMPO_PASSWORD =
            Target.the("campo contraseña").located(By.id("input-password"));

    public static final Target CAMPO_CONFIRMAR_PASSWORD =
            Target.the("campo confirmar contraseña").located(By.id("input-confirm"));

    public static final Target CHECKBOX_PRIVACIDAD =
            Target.the("checkbox política de privacidad")
                    .located(By.name("agree"));

    public static final Target BOTON_CONTINUAR =
            Target.the("botón continuar")
                    .located(By.xpath("//input[@value='Continue']"));

    public static final Target MENSAJE_CONFIRMACION =
            Target.the("mensaje de confirmación")
                    .located(By.xpath("//div[@id='content']//h1 | //div[@id='content']//p[contains(.,'Your Account Has Been Created')]"));

    public static final Target ENCABEZADO_EXITO =
            Target.the("encabezado de cuenta creada")
                    .located(By.cssSelector("#content h1"));
}
