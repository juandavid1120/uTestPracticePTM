package co.com.comercialcard.questions.practiceform;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.comercialcard.userinterfaces.practiceform.PracticeForm.*;

public class PracticeForm implements Question<Boolean> {

    private String fragment;

    String getTextSpamEmailUserValidation;


    public PracticeForm containsFragment(String fragment) {
        this.fragment = fragment;
        return this;
    }

    public PracticeForm is(){
        return this;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String actualMessage=VALIDATION_MESSAGE_QUESTION.resolveFor(actor).getText().trim();
        return actualMessage.contains(fragment);
    }

    public static PracticeForm practiceForm(){
        return new PracticeForm();
    }
}
