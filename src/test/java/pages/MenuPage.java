package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MenuPage extends BasePage {

    @FindBy(css = ".shopping_cart_link")
    private WebElement cartBtn;
    @FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;
    @FindBy(css = "#react-burger-menu-btn")
    private WebElement menuBtn;
    @FindBy(css = "#logout_sidebar_link")
    private WebElement logoutBtn;


    public MenuPage(WebDriver driver) {
        super(driver);
    }

    public void openCart() {
        waitForElement(cartBtn);
        clickElement(cartBtn);
    }

    public int getCartBadgeCount() {
        try {
            return Integer.parseInt(cartBadge.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean isCartBadgeDisplayed() {
        try {
            return cartBadge.isDisplayed();
        } catch (Exception e) {
            return false;
        }

    }

    public void openMenu() {
        clickElement(menuBtn);
    }

    public void clickLogout() {
        clickElement(logoutBtn);
    }

}
