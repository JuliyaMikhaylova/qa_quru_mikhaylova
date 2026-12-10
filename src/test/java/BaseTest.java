import org.junit.jupiter.api.AfterEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class BaseTest {
    @AfterEach
    void AfterEach(){
        closeWebDriver();
    }

}
