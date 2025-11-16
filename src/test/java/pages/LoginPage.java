package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.Utilities;

public class LoginPage extends BasePage {

    //Locators on page
    @FindBy(css = "#user-name")
    private WebElement username;
    @FindBy(css = "#password")
    private WebElement password;
    @FindBy(css = ".submit-button.btn_action")
    private WebElement loginButton;
    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;


    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Methods

    // fill in username and password fields and click login button
    public void login(String username, String password) {
        try {
            enterUsername(username);
            enterPassword(password);
            clickLogin();
        } catch (Exception e) {
            try {
                String url = Utilities.getData("URL");
                driver.get(url);
            } catch (Exception ex) {
                driver.get("https://www.saucedemo.com/");
            }
            enterUsername(username);
            enterPassword(password);
            clickLogin();
        }
    }

    // Helper methods
    public void enterUsername(String username) {
        fillText(this.username, username);
    }

    public void enterPassword(String password) {
        fillText(this.password, password);
    }

    public void clickLogin() {
        clickElement(loginButton);
    }

    // Check if login is successful by verifying the URL contains "inventory.html"
    public boolean isLoginSuccessful() {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    // Get error message text
    public String getErrorMessage() {
        return getText(errorMessage);

    }




}

