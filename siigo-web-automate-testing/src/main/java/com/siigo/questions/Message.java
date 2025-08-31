package com.siigo.questions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import static org.junit.Assert.assertEquals;

public class Message implements Question<String> {

    private final Target target;
    private final String expectedMessage;

    public Message(Target target, String expectedMessage) {
        this.target = target;
        this.expectedMessage = expectedMessage;
    }

    public static Message expected(Target target, String expectedMessage) {
        return new Message(target, expectedMessage);
    }

    @Override
    public String answeredBy(Actor actor) {
        String actualMessage = Text.of(target).answeredBy(actor);
        assertEquals(expectedMessage, actualMessage);
        return actualMessage;
    }
}
