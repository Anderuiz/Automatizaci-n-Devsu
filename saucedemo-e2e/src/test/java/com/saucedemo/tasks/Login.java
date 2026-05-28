package com.saucedemo.tasks;

import com.saucedemo.pages.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.annotations.Subject;

/**
 * Task: Iniciar sesión en SauceDemo.
 *
 * <p>Encapsula la interacción con el formulario de login:
 * ingresar usuario, contraseña y hacer clic en el botón de autenticación.</p>
 */
@Subject("iniciar sesión con usuario '#usuario'")
public class Login implements Task {

    private final String usuario;
    private final String contrasena;

    private Login(String usuario, String contrasena) {
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    /**
     * Factory method para crear el task de login.
     *
     * @param usuario   nombre de usuario
     * @param contrasena contraseña del usuario
     * @return instancia de Login configurada
     */
    public static Login conCredenciales(String usuario, String contrasena) {
        return new Login(usuario, contrasena);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Enter.theValue(usuario).into(LoginPage.CAMPO_USUARIO),
            Enter.theValue(contrasena).into(LoginPage.CAMPO_CONTRASENA),
            Click.on(LoginPage.BOTON_LOGIN)
        );
    }
}
