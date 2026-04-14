package com.opencart.screenplay.tasks;

import com.opencart.screenplay.ui.RegistroPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RegistrarseComo implements Task {

    private final String nombre;
    private final String apellido;
    private final String email;
    private final String telefono;
    private final String password;

    public RegistrarseComo(String nombre, String apellido, String email,
                           String telefono, String password) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.password = password;
    }

    public static RegistrarseComo conDatos(String nombre, String apellido,
                                           String email, String telefono,
                                           String password) {
        return instrumented(RegistrarseComo.class, nombre, apellido, email, telefono, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(RegistroPage.REGISTER_URL),
                Enter.theValue(nombre).into(RegistroPage.CAMPO_NOMBRE),
                Enter.theValue(apellido).into(RegistroPage.CAMPO_APELLIDO),
                Enter.theValue(email).into(RegistroPage.CAMPO_EMAIL),
                Enter.theValue(telefono).into(RegistroPage.CAMPO_TELEFONO),
                Enter.theValue(password).into(RegistroPage.CAMPO_PASSWORD),
                Enter.theValue(password).into(RegistroPage.CAMPO_CONFIRMAR_PASSWORD)
        );
    }
}
