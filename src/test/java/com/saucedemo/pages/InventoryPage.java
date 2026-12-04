package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class InventoryPage
{
    private final WebDriver driver;
    private final WebDriverWait wait;
    public InventoryPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public boolean isLoaded()
    {
        return !driver.findElements(By.cssSelector(".inventory_list")).isEmpty();
    }
    public void addProduct(String productName)
    {
        String productID = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
        driver.findElement(By.id(productID)).click();
    }
    public void removeProduct(String productName)
    {
        String productId = "remove-" + productName.toLowerCase().replace(" ", "-");
        wait.until(ExpectedConditions.elementToBeClickable(By.id(productId))).click();
    }
    public String cartCount()
    {
        List<WebElement> badges = driver.findElements(By.cssSelector(".shopping_cart_badge"));
        return badges.isEmpty() ? "0" : badges.get(0).getText();
    }
    public void sortPriceLowToHigh()
    {
        new Select(driver.findElement(By.cssSelector("[data-test='product-sort-container']"))).selectByValue("lohi");
    }
    public double firstProductPrice()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".inventory_item_price")));
        return price(driver.findElement(By.cssSelector(".inventory_item_price")).getText());
    }
    private double price(String value)
    {
        return Double.parseDouble(value.replace("$", ""));
    }
    public void openCart()
    {
        driver.findElement(By.className("shopping_cart_link")).click();
    }
}
