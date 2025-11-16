package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    private static final int TIMEOUT = 3;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
        PageFactory.initElements(driver, this);
    }

    public void fillText(WebElement element, String text) {
        highlightElement(element);
        waitForElement(element);
        element.clear();
        element.sendKeys(text);
    }

    public void clickElement(WebElement element) {
        highlightElement(element);
        waitForClickable(element);
        element.click();
    }

    public String getText(WebElement element) {
        highlightElement(element);
        waitForElement(element);
        return element.getText();
    }

    public void waitForElement(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void highlightElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        String originalStyle = element.getAttribute("style");
        if (originalStyle == null) {
            originalStyle = "";
        }
        String highlightStyle = "border: 3px solid red !important; " +
                "background-color: #ffff66 !important;";
        js.executeScript(
                "arguments[0].setAttribute('style', arguments[1]);",
                element, highlightStyle);
        js.executeScript(
                "setTimeout(function(){arguments[0].setAttribute('style', arguments[1]);}, 1000);",
                element, originalStyle);

    }

}