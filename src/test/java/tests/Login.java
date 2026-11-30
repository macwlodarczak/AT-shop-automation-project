package tests;

import framework.models.UserDto;
import framework.pages.BasePage;
import framework.pages.Dashboard;
import framework.pages.LoginPage;
import framework.utils.DataReader;
import framework.utils.TestDataFactory;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Login extends Base {

    @Test
    public void should_login_successfully_When_correct_credentials() {
        TestDataFactory td = new TestDataFactory();

        UserDto client;
        LoginPage loginPage = new LoginPage(driver);
        Dashboard db = new Dashboard(driver);

        try {
            client = td.getUserByUsername("client");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        loginPage.getPage(BasePage.hostUrl());

        loginPage.login(client.getUsername(), client.getPassword());

        String welcomeTitle = db.getWelcomeTitle();
        assertEquals(String.format("Welcome, %s!", client.getFirstName()), welcomeTitle, "should be \"Welcome, Alice!\"");
    }
}
