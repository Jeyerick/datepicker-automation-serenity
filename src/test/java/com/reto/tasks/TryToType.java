package com.reto.tasks;

import com.reto.ui.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Enter;

public class TryToType implements Task {
    private final String text;

    private TryToType(String text) {
        this.text = text;
    }

    public static TryToType manual(String text) {
        return new TryToType(text);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Clear.field(DatepickerPage.INPUT),
                Enter.theValue(text).into(DatepickerPage.INPUT)
        );
    }
}
