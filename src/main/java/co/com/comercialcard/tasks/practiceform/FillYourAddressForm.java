package co.com.comercialcard.tasks.practiceform;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.comercialcard.userinterfaces.practiceform.PracticeForm.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FillYourAddressForm implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(

                WaitUntil.the(BUTTON_ADD_YOUR_ADDRESS_FORM, isVisible()).forNoMoreThan(15).seconds(),
                JavaScriptClick.on(BUTTON_ADD_YOUR_ADDRESS_FORM)
        );
    }

    public static FillYourAddressForm fillYourAddressForm() {
        return new FillYourAddressForm();
    }
}
