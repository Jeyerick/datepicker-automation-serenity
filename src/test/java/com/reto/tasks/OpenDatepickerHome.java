package com.reto.tasks;

import com.reto.ui.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class OpenDatepickerHome implements Task {

    public static OpenDatepickerHome page() {
        return new OpenDatepickerHome();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(DatepickerPage.HOME_URL));
    }
}
