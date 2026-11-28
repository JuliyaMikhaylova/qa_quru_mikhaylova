import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class TestsAutomationPracticeForm {

    @Test
    void successfulInputForm (){
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Юлия");
        $("#lastName").setValue("Михайлова");
        $("#userEmail").setValue("njun@mail.ru");
        $("#gender-radio-2").selectRadio("female");
        $("#userNumber").setValue("1111111111");
        $("#dateOfBirthInput").setValue("28 Nov 1987");
        //$("#subjectsInput").setValue("biology");
       // $("[data-testid=welcome-message]").shouldBe(text(msg));

        closeWebDriver();
    }
}
