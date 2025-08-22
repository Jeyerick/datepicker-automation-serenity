package com.reto.tasks;

import com.reto.ui.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Switch;
import org.openqa.selenium.By;

public class SwitchToDemoFrame implements Task {

    public static SwitchToDemoFrame iframe() {
        return new SwitchToDemoFrame();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Switch.toFrame(DatepickerPage.IFRAME.resolveFor(actor)));
    }
}
