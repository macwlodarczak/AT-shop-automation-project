package framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private By usernameInputField = By.id("username");
    private By passwordInputField = By.id("password");
    private By signInBtn = By.xpath("//button[text()='Sign in']");
    private By errorToast = By.cssSelector("[data-testid='toast-description']");

// <div class="_description_m7cgv_111" data-testid="toast-description">Invalid username/password</div>

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        enterText(usernameInputField, username);
        enterText(passwordInputField, password);
        click(signInBtn);
    }
    public String getErrorToastMessage() {
        return getText(errorToast);
    }
}
