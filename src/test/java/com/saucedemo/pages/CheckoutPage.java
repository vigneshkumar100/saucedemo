package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage
{
    private final WebDriver driver;
    private final WebDriverWait wait;
    public CheckoutPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void enterInformation(String first, String last, String postal)
    {
        driver.findElement(By.id("first-name")).sendKeys(first);
        driver.findElement(By.id("last-name")).sendKeys(last);
        driver.findElement(By.id("postal-code")).sendKeys(postal);
        driver.findElement(By.id("continue")).click();
    }
    public String errorMessage()
    {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-message-container h3"))).getText();
    }
    public double itemTotal()
    {
        return money(driver.findElement(By.className("summary_subtotal_label")).getText());
    }
    public double tax()
    {
        return money(driver.findElement(By.className("summary_tax_label")).getText());
    }
    public double total()
    {
        return money(driver.findElement(By.className("summary_total_label")).getText());
    }
    private double money(String text)
    {
        return Double.parseDouble(text.substring(text.indexOf('$') + 1));
    }
    public void finish()
    {
        driver.findElement(By.id("finish")).click();
    }
    public String confirmation()
    {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("complete-header"))).getText();
    }
}
