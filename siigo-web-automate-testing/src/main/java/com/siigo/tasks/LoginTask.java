package com.siigo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.Wait;
import static com.siigo.userinterfaces.LoginPage.PASSWORD;
import static com.siigo.userinterfaces.LoginPage.USERNAME;
import static com.siigo.userinterfaces.LoginPage.LOGIN_BUTTON;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.questions.WebElementQuestion.the;

public class LoginTask implements Task {

    private final String usuario;
    private final String contrasena;

    public LoginTask(String usuario, String contrasena) {
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public static LoginTask withCredentials(String email, String password) {
        return new LoginTask(email, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Wait.until(the(USERNAME), isVisible()).forNoMoreThan(25).seconds(),
                Enter.theValue(usuario).into(USERNAME),
                Enter.theValue(contrasena).into(PASSWORD),
                Click.on(LOGIN_BUTTON)
        );
    }
}
