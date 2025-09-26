package co.com.comercialcard.userinterfaces.practiceform;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

import static org.openqa.selenium.By.*;

public class PracticeForm extends PageObject {
    public static final Target JOIN_TODAY = Target
            .the("join today")
            .located(xpath("//a [@ class = 'unauthenticated-nav-bar__sign-up']"));

    public static final Target FIRST_NAME = Target
                .the("User first name")
                .located(id("firstName"));

    public static final Target LAST_NAME = Target
            .the("User lastName")
            .located(id("lastName"));

    public static final Target EMAIL = Target
            .the("User EMAIL")
            .located(id("email"));
    public static final Target BIRTH_MONTH = Target
            .the(" User birthMonth")
            .located(id("birthMonth"));

    public static final Target BIRTH_DAY = Target
            .the("User birthDay")
            .located(id("birthDay"));

    public static final Target BIRTH_YEAR = Target
            .the("User birthYear")
            .located(id("birthYear"));

    public static final Target BUTTON_TELL_ABOUT_YOURSELF_FORM = Target
             .the("button tell us about yourself form")
             .located(xpath("//button [@ class = 'btn btn-blue']"));
    public static final Target BUTTON_ADD_YOUR_ADDRESS_FORM = Target
            .the("Button add your address form")
            .located(xpath("//button [@ class = 'btn btn-blue']"));
    public static final Target YOUR_COMPUTER = Target
            .the("User your computer")
            .located(cssSelector("#web-device > div:nth-child(1) > div.ui-select-box > div > div.ui-select-match > span"));
    public static final Target YOUR_COM_WINDOWS = Target
            .the("User your computer")
            .located(xpath("/html/body/ui-view/main/section/div/div[2]/div/div[2]/div/div[1]/div[3]/div[1]/div[1]/div[2]/div/ul/li/div[4]/span/div"));
    public static final Target VERSION_VISTA = Target
            .the("User your computer")
            .located(xpath("/html/body/ui-view/main/section/div/div[2]/div/div[2]/div/div[1]/div[3]/div[1]/div[2]/div[2]/div/ul/li/div[3]/span/div"));
    public static final Target VERSION = Target
            .the("User version")
            .located(xpath("//*[@id='web-device']/div[2]/div[2]/div/div[1]/span"));
    public static final Target LENGUAGE = Target
            .the("User lenguage")
            .located(xpath("//*[@id='web-device']/div[3]/div[2]/div/div[1]/span"));
    public static final Target LENGUAGE_ENGLISH = Target
            .the("User lenguage inglish")
            .located(xpath("/html/body/ui-view/main/section/div/div[2]/div/div[2]/div/div[1]/div[3]/div[1]/div[3]/div[2]/div/ul/li/div[13]/span/div"));
    public static final Target YOUR_MOBILE_DIVICE = Target
            .the("User mobile divice ")
            .located(xpath("//*[@id='mobile-device']/div[1]/div[2]/div/div[1]/span"));
    public static final Target YOUR_MOBILE_DIVICE_SAMSUNG = Target
            .the("User mobile divice samsung ")
            .located(xpath("/html/body/ui-view/main/section/div/div[2]/div/div[2]/div/div[1]/div[3]/div[2]/div[1]/div[2]/div/ul/li/div[41]"));
    public static final Target MODEL = Target
            .the("User model")
            .located(xpath("//*[@id='mobile-device']/div[2]/div[2]/div/div[1]/span"));
    public static final Target MODEL_SGH = Target
            .the("User model")
            .located(xpath("/html/body/ui-view/main/section/div/div[2]/div/div[2]/div/div[1]/div[3]/div[2]/div[2]/div[2]/div/ul/li/div[3]/span/div"));
    public static final Target OPERATING_SYSTEM = Target
            .the("User operating system")
            .located(xpath("//*[@id=\"mobile-device\"]/div[3]/div[2]/div/div[1]/span"));
    public static final Target OPERATING_SYSTEM_SYMBIAN = Target
            .the("User operating system")
            .located(xpath("/html/body/ui-view/main/section/div/div[2]/div/div[2]/div/div[1]/div[3]/div[2]/div[3]/div[2]/div/ul/li/div[3]/span/div"));
    public static final Target BUTTON_TELL_US_ABOUT_YOUR_DEVICES_FORM = Target
            .the("Button tell us about your devices_form ")
            .located(xpath("//button[contains(@class,'btn btn-blue pull-right')]"));
    public static final Target PASSWORD = Target
            .the("User password")
            .located(id("password"));
    public static final Target COMFIRM_PASSWORD = Target
            .the("Confirm user Password")
            .located(id("confirmPassword"));
    public static final Target STAY_INFORMED = Target
            .the("confirmPassword")
            .located(name("newsletterOptIn"));
    public static final Target TERMS_OF_USE = Target
            .the("Term of use")
            .located(id("termOfUse"));
    public static final Target PRIVACY_AND_SECURITY = Target
            .the("Privacy and security policy")
            .located(id("privacySetting"));
    public static final Target BUTTON_COMPLETE_SETUP = Target
            .the("button complete register")
            .located(id("laddaBtn"));
    public static Target VALIDATION_MESSAGE_QUESTION = Target
            .the("Validation message")
            .located(xpath("//p[contains(@class,'welcome-lead')]"));
    public static final Target ACCEPT_COOKIES = Target.the("Accept cookies button")
            .located(id("onetrust-accept-btn-handler"));
}
