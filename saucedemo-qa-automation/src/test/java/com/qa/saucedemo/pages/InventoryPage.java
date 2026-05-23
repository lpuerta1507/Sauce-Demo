package com.qa.saucedemo.pages;

import com.qa.saucedemo.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage extends BasePage {
    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By inventoryItems = By.cssSelector("[data-test='inventory-item']");
    private final By shoppingCart = By.cssSelector("[data-test='shopping-cart-link']");
    private final By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By closeMenuButton = By.id("react-burger-cross-btn");

    private final By backpackAddButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By bikeLightAddButton = By.id("add-to-cart-sauce-labs-bike-light");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDashboardDisplayed() {
        return isDisplayed(pageTitle) && getText(pageTitle).equalsIgnoreCase("Products");
    }

    public int getProductsCount() {
        List<WebElement> products = waitAllVisible(inventoryItems);
        return products.size();
    }

    public void addTwoProductsToCart() {
        click(backpackAddButton);
        click(bikeLightAddButton);
    }

    public int getCartBadgeQuantity() {
        return Integer.parseInt(getText(cartBadge));
    }

    public void goToCart() {
        click(shoppingCart);
    }

    /**
     * SauceDemo no muestra el nombre del usuario en el dashboard.
     * Como validación equivalente de sesión visible, validamos la existencia del menú de usuario/logout.
     */
    public boolean isUserSessionVisible() {
        click(menuButton);
        boolean logoutVisible = isDisplayed(logoutLink);
        click(closeMenuButton);
        return logoutVisible;
    }
}
