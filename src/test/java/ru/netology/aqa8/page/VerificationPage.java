package ru.netology.aqa8.page;

import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {
    private final SelenideElement codeField = $("[data-test-id=code] input");
    private final SelenideElement verifyButton = $("[data-test-id=action-verify]");
    private final SelenideElement errorNotification = $("[data-test-id=error-notification] .notification__content");

    public void verifyNotificationVisibility() {
        codeField.shouldBe(visible, Duration.ofSeconds(15));
    }

    public void verify(String code) {
        codeField.setValue(code);
        verifyButton.click();
    }

    public DashboardPage validVerify(String code) {
        verify(code);
        return new DashboardPage();
    }

    public void verifyErrorNotification(String expectedText) {
        errorNotification.shouldBe(visible, Duration.ofSeconds(15))
                .shouldHave(text(expectedText));
    }
}

