package testCases;

import io.qameta.allure.Allure;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utilities.Constants;

public class E2ETest extends BaseTest {

    @Test
    public void sanityE2E() {

        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);
        MenuPage menuPage = new MenuPage(driver);

        Allure.step("Login with standard user", () -> {
            loginPage.login(Constants.STANDARD_USER, Constants.PASSWORD);
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html"),
                    "Expected to be on inventory page after login");
        });

        Allure.step("Open product 'Sauce Labs Backpack' and verify", () -> {
            productPage.openProductPage("Sauce Labs Backpack");
            Assert.assertTrue(
                    productPage.isProductTitleDisplayed("Sauce Labs Backpack"),
                    "Expected product page for 'Sauce Labs Backpack'");
        });

        Allure.step("Back to inventory and verify", () -> {
            productPage.clickBackButton();
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html"),
                    "Expected to be back on inventory page after clicking Back");
        });

        Allure.step("Sort by price: low to high", inventoryPage::sortByPriceLowToHigh);

        Allure.step("Add 'Sauce Labs Onesie' to cart and verify badge", () -> {
            inventoryPage.addProductToCart("Sauce Labs Onesie");
            Assert.assertTrue(
                    menuPage.isCartBadgeDisplayed(),
                    "Expected cart badge to be displayed after adding a product to cart");
        });

        Allure.step("Open cart and verify item", () -> {
            menuPage.openCart();
            Assert.assertTrue(
                    cartPage.isProductInCart("Sauce Labs Onesie"),
                    "Expected 'Sauce Labs Onesie' to be in the cart");
        });

        Allure.step("Logout and verify", () -> {
            menuPage.openMenu();
            menuPage.clickLogout();
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("saucedemo.com"),
                    "Expected to be redirected to login page after logout"
            );
        });
    }
}
