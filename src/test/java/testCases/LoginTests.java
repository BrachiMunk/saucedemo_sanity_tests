package testCases;

import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import utilities.Constants;

public class LoginTests extends BaseTest {

    @Test
    public void loginWithoutPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(Constants.STANDARD_USER, "");
        String expectedErrorMessage = "Epic sadface: Password is required";
        String actualErrorMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage);
        refreshPage();

    }

    @Test
    public void lockedOutUserLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(Constants.LOCKED_OUT_USER, Constants.PASSWORD);
        String expectedErrorMessage = "Epic sadface: Sorry, this user has been locked out.";
        String actualErrorMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage,
                "Expected locked-out error message was not displayed.");
        refreshPage();
    }


    @Test
    public void nonExistingUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("non_existent_user", Constants.PASSWORD);
        String expectedErrorMessage = "Epic sadface: Username and password do not match any user in this service";
        String actualErrorMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage,
                "Expected invalid credential error was not displayed.");
        refreshPage();

    }

    @Test
    public void invalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(Constants.STANDARD_USER, "wrong_sauce");
        String expectedErrorMessage = "Epic sadface: Username and password do not match any user in this service";
        String actualErrorMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage,
                "Expected invalid credential error was not displayed.");
        refreshPage();
    }

    @Test
    public void validUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(Constants.STANDARD_USER, Constants.PASSWORD);
        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "User login failed - URL not as expected");
    }


}
