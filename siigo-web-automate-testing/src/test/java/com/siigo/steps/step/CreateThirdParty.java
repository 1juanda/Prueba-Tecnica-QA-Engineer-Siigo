package com.siigo.steps.step;


import com.siigo.questions.Message;
import com.siigo.tasks.CreateThirdPartyTask;
import com.siigo.tasks.NavigationTopBarTask;
import com.siigo.tasks.ThirdPartyProfileTask;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.thucydides.model.requirements.reports.ScenarioOutcome;

import static com.siigo.userinterfaces.ThirdPartyProfile.PROFILE;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CreateThirdParty {
    @Cuando("el usuario hace clic en +Crear y selecciona Clientes")
    public void ingresaApatadoClientes() {
        theActorInTheSpotlight().attemptsTo(
                NavigationTopBarTask.navigation()
        );
    }
    @Y("completa el formulario de cliente con {string}, {string}, {string}, {string}, {string}, {string}, dando despues guardar")
    public void selecciona(String identificacion, String nombres, String apellidos, String nombreComercial, String ciudad, String direccion) throws InterruptedException {
        Thread.sleep(3000);
        theActorInTheSpotlight().attemptsTo(
                CreateThirdPartyTask.create(identificacion, nombres, apellidos, nombreComercial, ciudad, direccion)
        );
    }
    @Entonces("el sistema debe redirigir al perfil del cliente creado {string}")
    public void pantallaCreaionCliente(String validacion) throws InterruptedException {
        theActorInTheSpotlight().attemptsTo(
                ThirdPartyProfileTask.thirdPartyProfile()
        );
        theActorInTheSpotlight().should(
                seeThat(Message.expected(PROFILE,validacion))
        );
    }
}