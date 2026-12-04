package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

@Feature("Authentication")
public class AuthenticationTest extends BaseTest {
    private static final String PASSWORD = System.getProperty("password", "secret_sauce");

    @Test(priority = 1,description = "Valid user can sign in and view inventory")
    public void validLogin() {
         LoginPage login = new LoginPage(driver);
         login.loginAs("standard_user", PASSWORD);
        Assert.assertTrue(new InventoryPage(driver).isLoaded(), "Inventory should be displayed after successful login");
    }

    @Test(priority =2,description = "Locked-out user is denied access")
    public void lockedOutUserCannotLogin() {
        LoginPage login = new LoginPage(driver);
        login.loginAs("locked_out_user", PASSWORD);
        Assert.assertTrue(login.errorMessage().contains("locked out"), "A clear locked-out error should be displayed");
    }

    @Test(priority =3, description = "Invalid credentials are rejected")
    public void invalidCredentialsAreRejected() {
        LoginPage login = new LoginPage(driver);
        login.loginAs("invalid_user", "wrong_password");
        Assert.assertTrue(login.errorMessage().contains("do not match"), "An authentication error should be displayed");
    }
}
