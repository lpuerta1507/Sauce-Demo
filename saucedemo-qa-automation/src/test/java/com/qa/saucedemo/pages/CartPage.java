package com.qa.saucedemo.pages;

import com.qa.saucedemo.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    private final By cartItems = By.cssSelector("[data-test='inventory-item']");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int getCartItemsCount() {
        return waitAllVisible(cartItems).size();
    }

    public void proceedToCheckout() {
        click(checkoutButton);
    }
}
