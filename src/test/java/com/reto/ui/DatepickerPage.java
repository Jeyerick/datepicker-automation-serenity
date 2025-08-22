package com.reto.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatepickerPage {
    public static final String HOME_URL = "https://jqueryui.com/datepicker/";

    public static final Target IFRAME = Target.the("iframe del demo")
            .located(By.cssSelector(".demo-frame"));

    public static final Target INPUT = Target.the("campo de fecha")
            .located(By.id("datepicker"));

    public static final Target NEXT_BUTTON = Target.the("botón de siguiente mes")
            .located(By.cssSelector(".ui-datepicker-next"));

    public static final Target DAY_IN_CALENDAR = Target.the("día {0} en el calendario")
            .locatedBy("//table[contains(@class,'ui-datepicker-calendar')]//a[text()='{0}']");
}
