package appium.tests;

import demo.project.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProducPageTC extends BaseTest {

    @Test
    public void testProductPage(){

        ProductPage productPage = new ProductPage(driver);
        productPage.addItemToCartByName("Jordan 6 Rings");
        productPage.goToCartPage();
        String productName = productPage.getProductName();
        Assert.assertEquals(productName, "Jordan 6 Rings");
    }
}
