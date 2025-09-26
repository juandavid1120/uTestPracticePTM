package co.com.comercialcard.tasks.practiceform;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.comercialcard.userinterfaces.practiceform.PracticeForm.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FillTheLastStepForm implements Task {
    private String password;

    public FillTheLastStepForm usingPassword(String password) {
        this.password = password;
        return this;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(PASSWORD, isVisible()).forNoMoreThan(4).seconds(),
                Enter.theValue(password).into(PASSWORD),

                Enter.theValue(password).into(COMFIRM_PASSWORD),

                Click.on(STAY_INFORMED),

                Click.on(TERMS_OF_USE),

                Click.on(PRIVACY_AND_SECURITY),

                Click.on(BUTTON_COMPLETE_SETUP),

                WaitUntil.the(VALIDATION_MESSAGE_QUESTION, isVisible()).forNoMoreThan(30).seconds()

        );

    }

    public static FillTheLastStepForm fillTheLastStepForm() {
        return new FillTheLastStepForm();
    }
}
