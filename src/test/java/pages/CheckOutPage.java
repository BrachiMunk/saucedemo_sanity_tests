package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckOutPage  extends BasePage{

        @FindBy(id = "first-name")
        private WebElement firstNameInput;
        @FindBy(id = "last-name")
        private WebElement lastNameInput;
        @FindBy(id = "postal-code")
        private WebElement postalCodeInput;
        @FindBy(id = "continue")
        private WebElement continueButton;
        @FindBy(css = ".title")
        private WebElement checkoutTitle;

        public CheckOutPage(WebDriver driver) {
            super(driver);
        }

    public boolean isCheckoutInfoPageLoaded() {
            return checkoutTitle.isDisplayed();
        }

        public void fillCustomerInformation(String firstName, String lastName, String postalCode) {
            fillText(firstNameInput, firstName);
            fillText(lastNameInput, lastName);
            fillText(postalCodeInput, postalCode);
        }

        public void clickContinueButton() {
            clickElement(continueButton);
        }
    }


