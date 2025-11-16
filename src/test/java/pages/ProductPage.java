package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ProductPage extends BasePage{
    public ProductPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = ".inventory_item")
    private List<WebElement> productCards;
    @FindBy(css = ".btn.btn_secondary.back.btn_large.inventory_details_back_button")
    private WebElement backButton;
    @FindBy(css = ".inventory_details_name")
    private WebElement productTitle;




    public void openProductPage(String productName) {
        for (WebElement card : productCards) {
            WebElement nameElement = card.findElement(By.cssSelector(".inventory_item_name"));
            if (nameElement.getText().equalsIgnoreCase(productName)) {
                clickElement(nameElement);
                return;
            }
        }
        throw new RuntimeException("Product not found: " + productName);
    }

    public  void clickBackButton() {
        clickElement(backButton);
    }

    public boolean isProductTitleDisplayed(String expectedTitle) {
        return productTitle.getText().equalsIgnoreCase(expectedTitle);
    }



}
