package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage
{
    private final WebDriver driver;
    private final WebDriverWait wait;
    public CartPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public boolean containsProduct(String name)
    {
        return driver.findElements(By.xpath("//div[@class='inventory_item_name' and normalize-space()='" + name + "']")).size() > 0;
    }
    public void checkout()
    {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();
    }
}
