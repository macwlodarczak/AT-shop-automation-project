package framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Dashboard extends BasePage{
    private By  welcomeUserTitle = By.xpath("//h1[@data-testid='home-welcome-title']");
    private By  userEmail = By.cssSelector("[data-testid='home-user-email']");

    public Dashboard(WebDriver driver) {
        super(driver);
    }


    public String getWelcomeTitle() {
        return getText(welcomeUserTitle);
    }

    public String getDashboardEmail() {
        return getText(userEmail);
    }


}
