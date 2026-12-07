package tests;

import framework.models.UserDto;
import framework.pages.BasePage;
import framework.pages.Dashboard;
import framework.pages.LoginPage;
import framework.utils.TestDataFactory;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class Login extends Base {

    @Test
    public void should_loginSuccessfully_when_credentialsAreCorrect() {
        TestDataFactory td = new TestDataFactory();
        UserDto client;
        LoginPage loginPage = new LoginPage(driver);
        Dashboard db = new Dashboard(driver);

        try {
            client = td.getUserByUsername("client2");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        loginPage.getPage(BasePage.hostUrl());

        loginPage.login(client.getUsername(), client.getPassword());

        String welcomeTitle = db.getWelcomeTitle();
        String dashboardEmail = db.getDashboardEmail();

        assertEquals(String.format("Welcome, %s!", client.getFirstName()), welcomeTitle, String.format("should be \"Welcome, %s!\"", client.getFirstName()));
        assertNotNull(dashboardEmail, "Email should not be null");
    }

    @Test
    public void should_rejectLogin_when_credentialsAreInvalid() {
        TestDataFactory td = new TestDataFactory();
        UserDto client;
        LoginPage loginPage = new LoginPage(driver);

        loginPage.getPage(BasePage.hostUrl());
        loginPage.login(td.createFakeUser(), td.createFakePassword());

        String errorMsg = loginPage.getErrorToastMessage();
        assertEquals("Invalid username/password", errorMsg, "smthng");
    }
}
