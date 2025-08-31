package com.siigo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import static com.siigo.userinterfaces.NavigationTopBar.CLIENT;
import static com.siigo.userinterfaces.NavigationTopBar.CREATE;

public class NavigationTopBarTask  implements Task {

    public static NavigationTopBarTask navigation() {
        return new NavigationTopBarTask();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CREATE),
                Click.on(CLIENT)
        );
    }
}
