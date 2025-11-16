package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends MenuPage {

    @FindBy(css = ".checkout_button")
    private WebElement checkoutButton;
    @FindBy(css = ".cart_item")
    private List<WebElement> cartItems;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Clear cart
    public void clearCart() {
        List<WebElement> items = driver.findElements(By.cssSelector(".cart_item"));

        for (WebElement item : items) {
            WebElement removeButton = item.findElement(By.cssSelector("button"));
            clickElement(removeButton);
        }
    }

    public boolean isProductInCart(String productName) {
        for (WebElement item : cartItems) {
            WebElement nameElement = item.findElement(By.cssSelector(".inventory_item_name"));
            if (nameElement.getText().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }
}


