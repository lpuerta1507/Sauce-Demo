package com.qa.saucedemo.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected List<WebElement> waitAllVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    protected void click(By locator) {
        waitClickable(locator).click();
        pauseForDemo();
    }

    protected void type(By locator, String value) {
        WebElement element = waitVisible(locator);
        element.clear();
        element.sendKeys(value);
        pauseForDemo();
    }

    /**
     * Pausa breve solo para fines demostrativos.
     * No reemplaza los explicit waits; únicamente permite visualizar mejor la ejecución.
     * Puede modificarse con: -DslowMo=700
     */
    protected void pauseForDemo() {
        long slowMo = Long.parseLong(System.getProperty("slowMo", "700"));
        if (slowMo <= 0) {
            return;
        }
        try {
            Thread.sleep(slowMo);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    protected String getText(By locator) {
        return waitVisible(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        return waitVisible(locator).isDisplayed();
    }
}
