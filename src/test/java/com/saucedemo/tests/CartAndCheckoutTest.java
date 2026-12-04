package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

@Feature("Cart and checkout")
public class CartAndCheckoutTest extends BaseTest
{
    private static final String PASSWORD = System.getProperty("password", "secret_sauce");
    private InventoryPage login()
    {
        new LoginPage(driver).loginAs(System.getProperty("username", "standard_user"), PASSWORD);
        return new InventoryPage(driver);
    }

    @Test(description = "Product can be added and removed from cart")
    @Description("Checks cart badge and product membership through add/remove operations")
    public void addAndRemoveProduct()
    {
        InventoryPage inventory = login();
        inventory.addProduct("Sauce Labs Backpack");
        Assert.assertEquals(inventory.cartCount(), "1");
        inventory.openCart();
        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.containsProduct("Sauce Labs Backpack"));
        driver.findElement(org.openqa.selenium.By.id("continue-shopping")).click();
        inventory.removeProduct("Sauce Labs Backpack");
        Assert.assertEquals(inventory.cartCount(), "0");
    }

    @Test(description = "Products sort by price ascending")
    public void sortByPriceAscending()
    {
        InventoryPage inventory = login();
        inventory.sortPriceLowToHigh();
        double first = inventory.firstProductPrice();
        Assert.assertEquals(first, 7.99, 0.001, "Cheapest product should appear first");
    }

    @Test(description = "Checkout requires mandatory customer information")
    public void checkoutRequiresFirstName()
    {
        InventoryPage inventory = login();
        inventory.addProduct("Sauce Labs Backpack");
        inventory.openCart();
        new CartPage(driver).checkout();
        new CheckoutPage(driver).enterInformation("", "Tester", "12345");
        Assert.assertTrue(new CheckoutPage(driver).errorMessage().toLowerCase().contains("first name"));
    }

    @Test(description = "Customer can complete checkout and total is calculated")
    public void completeCheckout()
    {
        InventoryPage inventory = login();
        inventory.addProduct("Sauce Labs Backpack");
        inventory.openCart();
        new CartPage(driver).checkout();
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.enterInformation("Test", "User", "12345");
        Assert.assertEquals(checkout.itemTotal(), 29.99, 0.001);
        Assert.assertEquals(checkout.total(), checkout.itemTotal() + checkout.tax(), 0.001, "Grand total must equal subtotal plus tax");
        checkout.finish();
        Assert.assertEquals(checkout.confirmation(), "Thank you for your order!");
    }
}
