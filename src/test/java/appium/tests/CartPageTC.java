package appium.tests;

import demo.project.pages.CartPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartPageTC extends BaseTest {


    @Test
    public void verifyCartPageTotalAmount() {

        CartPage cartPage = new CartPage(driver);

        double totalSum = cartPage.getProductsSum();
        double displayFormattedSum = cartPage.getTotalAmountDisplayed();

        Assert.assertEquals(totalSum, displayFormattedSum, "The calculated total sum does not match the displayed total amount.");

       cartPage.acceptTermsAndConditions();
       cartPage.submitOrder();
    }

}
