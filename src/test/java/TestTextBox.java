import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class TestTextBox {

        @Test
        void successfulInputUserName (){
            open("https://demoqa.com/text-box");
            $("#userName").setValue("Юлия Михайлова");
            $("#submit").scrollTo().click();
            $("#name").shouldBe(text("Name:Юлия Михайлова"));
            closeWebDriver();

}
    @Test
    void noInputUserName (){
        open("https://demoqa.com/text-box");
        $("#userEmail").setValue("njun@mail.ru");
        $("#submit").scrollTo().click();
        $("#name").shouldNot(exist);
        closeWebDriver();

    }


}