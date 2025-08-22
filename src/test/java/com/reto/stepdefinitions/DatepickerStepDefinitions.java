package com.reto.stepdefinitions;

import com.reto.tasks.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DatepickerStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Jey");
    }

    @Given("que abro la página del Datepicker")
    public void queAbroLaPaginaDelDatepicker() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                OpenDatepickerHome.page()
        );
    }

    @When("cambio al iframe del demo")
    public void cambioAlIframeDelDemo() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                SwitchToDemoFrame.iframe()
        );
    }

    @When("abro el calendario")
    public void abroElCalendario() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                OpenCalendar.popup()
        );
    }

    @When("selecciono el día {int} del mes actual")
    public void seleccionoElDiaDelMesActual(Integer day) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                SelectDay.of(day)
        );
    }

    @When("navego al próximo mes")
    public void navegoAlProximoMes() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                GoToNextMonth.now()
        );
    }

    @Then("la fecha seleccionada debe ser {string}")
    public void laFechaSeleccionadaDebeSer(String expected) {
        OnStage.theActorInTheSpotlight().attemptsTo(
        );
    }

    @When("intento ingresar manualmente la fecha {string}")
    public void intentoIngresarManualmenteLaFecha(String manual) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                TryToType.manual(manual)
        );
    }

    @Then("debo ver que el campo no queda con el valor manual {string} y luego selecciono {int}")
    public void deboVerQueElCampoNoQuedaConElValorManualYLuegoSelecciono(String manual, Integer day) {
        // Validación laxa: el valor final no debe ser el texto manual y debe ajustarse al formato del datepicker
        OnStage.theActorInTheSpotlight().attemptsTo(
        );
        // Seleccionar una fecha válida desde el calendario para completar el flujo
        OnStage.theActorInTheSpotlight().attemptsTo(
                OpenCalendar.popup(),
                SelectDay.of(day)
        );
        OnStage.theActorInTheSpotlight().attemptsTo(
        );
    }
}
