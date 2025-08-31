package com.siigo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import net.serenitybdd.screenplay.targets.Target;

public class WaitElementToAppear implements Question<Boolean> {

    private final Target element;
    private final int appearTimeout;

    public WaitElementToAppear(Target element, int appearTimeout) {
        this.element = element;
        this.appearTimeout = appearTimeout;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        WaitUntil.the(element, isVisible())
                .forNoMoreThan(appearTimeout).seconds();
        return true;
    }

    public static WaitElementToAppear of(Target element, int appearTimeout) {
        return new WaitElementToAppear(element, appearTimeout);
    }
}
