package ru.netology.aqa8.test;

import ru.netology.aqa8.data.DataHelper;
import ru.netology.aqa8.data.SQLHelper;
import ru.netology.aqa8.page.LoginPage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Selenide.open;

public class LoginTest {

    @AfterAll
    static void teardown() {
        SQLHelper.cleanDatabase();
    }

    @Test
    void shouldLoginSuccessfully() {
        var loginPage = open("http://localhost:9999", LoginPage.class);
        var authInfo = DataHelper.getAuthInfo();
        var verificationPage = loginPage.validLogin(authInfo.getLogin(), authInfo.getPassword());
        String realCodeFromDb = SQLHelper.getVerificationCode();
        var verificationCode = DataHelper.getVerificationCode(realCodeFromDb);
        var dashboardPage = verificationPage.validVerify(verificationCode.getCode());
    }
}

