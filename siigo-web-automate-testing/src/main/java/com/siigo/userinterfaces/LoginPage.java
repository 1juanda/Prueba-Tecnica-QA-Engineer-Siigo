package com.siigo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {
    public static final Target USERNAME = Target.the("campo de usuario")
            .locatedBy("#siigoSignInName");

    public static final Target PASSWORD = Target.the("campo de contraseña")
            .locatedBy("#siigoPassword");

    public static final Target LOGIN_BUTTON = Target.the("botón de login")
            .locatedBy("#siigoNext");

    public static final Target WELCOME_MESSAGE = Target.the("mensaje de bienvenida")
            .locatedBy("//div[contains(text(), ' Inicio ')]");

    public static final Target ERROR_MESSAGE = Target.the("mensaje de error")
            .locatedBy("(//p[contains(text(), 'Usuario o contraseña inválidos')])[2]");

    public static final Target LOADER_WORKING = Target.the("loader de procesamiento")
            .locatedBy("#working");
}
