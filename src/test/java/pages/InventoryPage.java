package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.Objects;

public class InventoryPage extends MenuPage {

    // Locators on page
    @FindBy(css = ".title")
    private WebElement pageTitle;
    @FindBy(css = ".inventory_item")
    private List<WebElement> products;
    @FindBy(css = "button.btn_inventory")
    private WebElement removeButton;
    @FindBy(css = "select.product_sort_container")
    private WebElement sortDropdown;




    // Constructor
    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    // Methods

    public List<WebElement> getProducts() {
        return products;
    }


    // Check that inventory page is loaded (title + URL)
    public boolean isPageLoaded() {
        waitForElement(pageTitle);
        return Objects.requireNonNull(driver.getCurrentUrl()).contains("inventory.html");
    }

    // Get number of products displayed on the page
    public int getProductCount() {
        waitForElement(pageTitle);
        return driver.findElements(By.cssSelector(".inventory_item")).size();
    }

    public void addProductToCart(String productName) {

        for (WebElement product : products) {

            WebElement nameElement =
                    product.findElement(By.cssSelector(".inventory_item_name"));
            String nameOnPage = nameElement.getText().trim();
            if (nameOnPage.equalsIgnoreCase(productName.trim())) {
                WebElement addButton =
                        product.findElement(By.cssSelector("button.btn_inventory"));
                waitForClickable(addButton);
                clickElement(addButton);
                break;
            }
        }

    }


    public void removeProduct() {
        List<WebElement> buttons = driver.findElements(By.cssSelector("button.btn_inventory"));
        for (WebElement btn : buttons) {
            if (btn.getText().equalsIgnoreCase("Remove")) {
                waitForElement(btn);
                clickElement(btn);
                break;
            }
        }
    }

    public void sortByPriceLowToHigh() {
        Select select = new Select(sortDropdown);
        select.selectByValue("lohi");
    }


}







