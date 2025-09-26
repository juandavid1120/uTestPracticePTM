package co.com.comercialcard.stepdefinition.practiceform;

import co.com.comercialcard.exceptions.practiceform.ValidationTextDoNotMatch;
import co.com.comercialcard.stepdefinition.Setup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;


import static co.com.comercialcard.userinterfaces.practiceform.PracticeForm.VALIDATION_MESSAGE_QUESTION;
import static co.com.comercialcard.util.data.factory.CreateUserDataFactory.getDataUser;
import static co.com.comercialcard.questions.practiceform.PracticeForm.practiceForm;
import static co.com.comercialcard.tasks.landingpage.OpenLandingPage.openLandingPage;
import static co.com.comercialcard.tasks.practiceform.BrowseToPracticeForm.browseToPracticeForm;
import static co.com.comercialcard.tasks.practiceform.FillAboutYourselfForm.fillAboutYourselfForm;
import static co.com.comercialcard.tasks.practiceform.FillYourAddressForm.fillYourAddressForm;
import static co.com.comercialcard.tasks.practiceform.FillYourDivicesFom.fillYourDivices;
import static co.com.comercialcard.tasks.practiceform.FillTheLastStepForm.fillTheLastStepForm;

import static co.com.comercialcard.exceptions.practiceform.ValidationTextDoNotMatch.VALIDATION_DO_NOT_MATCH;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

import static org.hamcrest.CoreMatchers.equalTo;

public class PracticeFormStepDefinition extends Setup {

    private static final String ACTOR_NAME = "User";
    private List <String> dataUser;
    private String validationMessage;


    @Given("the user is on the uTest landing page")
    public void theUserIsOnTheUTestLandingPage() {
        actorSetupTheBrowser(ACTOR_NAME);
        theActorInTheSpotlight().attemptsTo(
                openLandingPage()
        );
    }

    @When("he navigates to the registration form")
    public void heNavigatesToTheRegistrationForm() {
        theActorInTheSpotlight().attemptsTo(
                browseToPracticeForm()
        );
    }

    @When("he completes the Tell us about yourself section with:")
    public void heCompletesTheTellUsAboutYourselfSectionWith(io.cucumber.datatable.DataTable dataTable) {
        dataUser = getDataUser();

        theActorInTheSpotlight().attemptsTo(
                fillAboutYourselfForm()
                        .usingFirstName(dataUser.get(0))
                        .usingLastName(dataUser.get(1))
                        .usingEmail(dataUser.get(2))
                        .usingBirthMonth(dataTable.row(0).get(1))
                        .usingBirthDay(dataTable.row(1).get(1))
                        .usingBirthYear(dataTable.row(2).get(1))
        );
    }

    @When("he completes the Add your address section with:")
    public void heCompletesTheAddYourAddressSectionWith() {
        theActorInTheSpotlight().attemptsTo(
                fillYourAddressForm()
        );
    }

    @When("he completes the Tell us about your devices section")
    public void heCompletesTheTellUsAboutYourDevicesSection() {
        theActorInTheSpotlight().attemptsTo(
                fillYourDivices()
        );
    }

    @When("he completes the Last step section with:")
    public void heCompletesTheLastStepSectionWith(io.cucumber.datatable.DataTable dataTable) {
        theActorInTheSpotlight().attemptsTo(
                fillTheLastStepForm()
                        .usingPassword(dataTable.row(0).get(1)+dataUser.get(0))
        );
    }

    @Then("he should see the confirmation message")
    public void heShouldSeeTheConfirmationMessage(io.cucumber.datatable.DataTable dataTable) {
        validationMessage = dataTable.row(0).get(1);

        theActorInTheSpotlight().should(
                seeThat(practiceForm()
                        .containsFragment(validationMessage),
                        equalTo(true)
                )
                        .orComplainWith(
                                ValidationTextDoNotMatch.class,
                                String.format(VALIDATION_DO_NOT_MATCH, compareInWithSystemOutcome())
                        )
        );
    }

    private String compareInWithSystemOutcome() {
        return "\n" + "Data for test : System outcome"
                + "\n" + validationMessage + " "+validationMessage+ " : " + VALIDATION_MESSAGE_QUESTION.resolveFor(theActorInTheSpotlight()).getText();

    }

 }
