package com.siigo.steps.step;

import com.siigo.questions.Message;
import com.siigo.questions.WaitElementToAppear;
import com.siigo.tasks.LoginTask;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Cuando;
import static com.siigo.userinterfaces.LoginPage.*;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class Login {

    @Dado("que juan ingresa las credenciales {string}, {string} para loguearse")
    public void ElUsuarioIngresaAplicacion(String usuario, String contrasena) {
        theActorInTheSpotlight().attemptsTo(
                LoginTask.withCredentials(usuario,contrasena)
        );
    }

    @Cuando("valide las credenciales")
    public void seValidanCredenciales() {
        theActorInTheSpotlight().should(
                seeThat(WaitElementToAppear.of(LOADER_WORKING,25))
        );
    }

    @Entonces("el verifica el login con el mensaje {string}, {string}")
    public void validaMensajes(String validacion, String mensaje) {
        if(validacion.equals("exitosa")){
        theActorInTheSpotlight().should(
                seeThat(Message.expected(WELCOME_MESSAGE,mensaje))
        );
        } else{
            theActorInTheSpotlight().should(
                    seeThat(Message.expected(ERROR_MESSAGE,mensaje))
            );
        }
    }
}
