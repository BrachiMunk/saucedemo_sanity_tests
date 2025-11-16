package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;
import utilities.Constants;

import java.util.Objects;


public class InventoryTests extends BaseTest {

    @BeforeMethod
    public void setUpForTests() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(Constants.STANDARD_USER, Constants.PASSWORD);
    }


    @Test
    public void inventoryPageLoad() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(inventoryPage.isPageLoaded(),
                "Inventory page did not load correctly.");
    }

    @Test
    public void productCountOnPage() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(inventoryPage.getProductCount(), 6,
                "Expected 6 products on the inventory page.");
    }


    @Test
    public void addProductToCart() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.addProductToCart("Sauce Labs Bolt T-Shirt");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 2,
                "Cart badge count is incorrect after adding products.");
    }

    @Test
    public void openCart() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        MenuPage menuPage = new MenuPage(driver);
        menuPage.openCart();
        Assert.assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("cart.html"),
                "Expected to be on the cart page.");
    }

    @Test
    public void removeProductFromCart() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);
        MenuPage menuPage = new MenuPage(driver);
        menuPage.openCart();
        cartPage.clearCart();
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.removeProduct();
        Assert.assertFalse(inventoryPage.isCartBadgeDisplayed(),
                "Cart badge should not be displayed after removing the product.");

    }

}
