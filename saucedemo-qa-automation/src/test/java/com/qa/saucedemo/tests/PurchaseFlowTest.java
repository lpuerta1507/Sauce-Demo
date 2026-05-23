package com.qa.saucedemo.tests;

import com.qa.saucedemo.base.BaseTest;
import com.qa.saucedemo.pages.CartPage;
import com.qa.saucedemo.pages.CheckoutPage;
import com.qa.saucedemo.pages.InventoryPage;
import com.qa.saucedemo.pages.LoginPage;
import com.qa.saucedemo.utils.ConfigReader;
import com.qa.saucedemo.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PurchaseFlowTest extends BaseTest {

    @Test(description = "Login exitoso y flujo funcional de compra en SauceDemo")
    public void validateSuccessfulPurchaseFlow() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));

            InventoryPage inventoryPage = new InventoryPage(driver);
            Assert.assertTrue(inventoryPage.isDashboardDisplayed(), "No se visualiza el dashboard de productos.");
            Assert.assertTrue(inventoryPage.getProductsCount() > 0, "No existen productos visibles en el dashboard.");
            Assert.assertTrue(inventoryPage.isUserSessionVisible(), "No se visualiza una sesión válida de usuario/menu logout.");

            inventoryPage.addTwoProductsToCart();
            Assert.assertEquals(inventoryPage.getCartBadgeQuantity(), 2, "La cantidad del carrito no coincide.");

            inventoryPage.goToCart();
            CartPage cartPage = new CartPage(driver);
            Assert.assertEquals(cartPage.getCartItemsCount(), 2, "No se agregaron dos productos al carrito.");

            cartPage.proceedToCheckout();
            CheckoutPage checkoutPage = new CheckoutPage(driver);
            checkoutPage.fillCheckoutInformation(
                    ConfigReader.get("firstName"),
                    ConfigReader.get("lastName"),
                    ConfigReader.get("postalCode")
            );
            checkoutPage.finishPurchase();

            Assert.assertEquals(checkoutPage.getFinalMessage(), "Thank you for your order!", "El mensaje final no es el esperado.");
        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot(driver, "validateSuccessfulPurchaseFlow_exception");
            throw e;
        }
    }
}
