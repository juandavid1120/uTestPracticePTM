package co.com.comercialcard.tasks.practiceform;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.conditions.Check;

import static co.com.comercialcard.userinterfaces.practiceform.PracticeForm.*;

public class BrowseToPracticeForm implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // If the cookie banner appears, close it first.
                Check.whether(ACCEPT_COOKIES.resolveFor(actor).isVisible())
                    .andIfSo(Click.on(ACCEPT_COOKIES)),
                JavaScriptClick.on(JOIN_TODAY)
        );
    }

    public static BrowseToPracticeForm browseToPracticeForm(){
        return new BrowseToPracticeForm();
    }
}
