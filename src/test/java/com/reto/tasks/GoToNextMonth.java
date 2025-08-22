package com.reto.tasks;

import com.reto.ui.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class GoToNextMonth implements Task {

    public static GoToNextMonth now() {
        return new GoToNextMonth();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(DatepickerPage.NEXT_BUTTON));
    }
}
