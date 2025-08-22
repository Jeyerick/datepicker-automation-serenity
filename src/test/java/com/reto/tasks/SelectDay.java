package com.reto.tasks;

import com.reto.ui.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class SelectDay implements Task {
    private final int day;

    private SelectDay(int day) {
        this.day = day;
    }

    public static SelectDay of(int day) {
        return new SelectDay(day);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DatepickerPage.DAY_IN_CALENDAR.of(String.valueOf(day)))
        );
    }
}
