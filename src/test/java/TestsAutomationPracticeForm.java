import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class TestsAutomationPracticeForm extends BaseTest {



    @Test
    void successfulInputForm (){
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Юлия");
        $("#lastName").setValue("Михайлова");
        $("#userEmail").setValue("njun@mail.ru");
        $("#gender-radio-2").selectRadio("Female");
        $("#userNumber").setValue("1111111111");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption(2);
        $(".react-datepicker__year-select").selectOption("1987");
        $(".react-datepicker__day--022").click();
        $("#subjectsInput").setValue("biology").pressEnter();
        $("#hobbies-checkbox-1").setSelected(true);
        $("#uploadPicture").uploadFromClasspath("image_1.jpg");
        $("#currentAddress").setValue("currentAddress");
        $("#react-select-3-input").setValue("NCR").pressEnter();
        $("#react-select-4-input").setValue("Delhi").pressEnter();
        $("#submit").click();
        $("#example-modal-sizes-title-lg").shouldBe(text("Thanks for submitting the form"));
        $(".table-striped").shouldHave(text("Student Name"), text("Юлия Михайлова"));
        $(".table-striped").shouldHave( text("Student Email"),text("njun@mail.ru"));
        $(".table-striped").shouldHave(text("Gender"),text("Female"));
        $(".table-striped").shouldHave( text("Date of Birth"),text("22 March,1987"));
        $(".table-striped").shouldHave(text("Mobile"),text("1111111111"));
        $(".table-striped").shouldHave( text("Subjects"),text("Biology"));
        $(".table-striped").shouldHave(  text("Hobbies"),text("Sports"));
        $(".table-striped").shouldHave(text("Picture"),text("image_1.jpg"));
        $(".table-striped").shouldHave( text("Address"),text("currentAddress"));
        $(".table-striped").shouldHave(text("State and City"),text("NCR Delhi")  );
    }
    @Test
    void noMobileInputForm (){
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Юлия");
        $("#lastName").setValue("Михайлова");
        $("#userEmail").setValue("njun@mail.ru");
        $("#gender-radio-2").selectRadio("Female");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption(2);
        $(".react-datepicker__year-select").selectOption("1987");
        $(".react-datepicker__day--016").click();
        $("#submit").scrollTo().click();
        $("#example-modal-sizes-title-lg").shouldNot(exist);

    }
    @Test
    void noFirstNameInputForm (){
        open("https://demoqa.com/automation-practice-form");
        $("#lastName").setValue("Михайлова");
        $("#userEmail").setValue("njun@mail.ru");
        $("#userNumber").setValue("1111111111");
        $("#gender-radio-2").selectRadio("Female");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption(2);
        $(".react-datepicker__year-select").selectOption("1987");
        $(".react-datepicker__day--016").click();
        $("#submit").scrollTo().click();
        $("#example-modal-sizes-title-lg").shouldNot(exist);

    }
    @Test
    void noDomainMailInputForm (){
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Юлия");
        $("#lastName").setValue("Михайлова");
        $("#userEmail").setValue("njun@mail.");
        $("#userNumber").setValue("1111111111");
        $("#gender-radio-2").selectRadio("Female");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption(2);
        $(".react-datepicker__year-select").selectOption("1987");
        $(".react-datepicker__day--016").click();
        $("#submit").scrollTo().click();
        $("#example-modal-sizes-title-lg").shouldNot(exist);

    }
    @Test
    void requiredFildsOnlyInputForm (){
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Юлия");
        $("#lastName").setValue("Михайлова");
        $("#userEmail").setValue("njun@mail.ru");
        $("#userNumber").setValue("1111111111");
        $("#gender-radio-2").selectRadio("Female");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption(2);
        $(".react-datepicker__year-select").selectOption("1987");
        $(".react-datepicker__day--016").click();
        $("#submit").scrollTo().click();
        $("#example-modal-sizes-title-lg").shouldBe(text("Thanks for submitting the form"));

    }
}
