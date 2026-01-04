package demo.project.pages;

import demo.project.utils.AndroidActions;
import demo.project.utils.AppiumUtils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage extends AndroidActions {

    AndroidDriver driver;
    public ProductPage(AndroidDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //Locators

    @AndroidFindBy(xpath="//android.widget.TextView[@text='ADD TO CART']")
    private List<WebElement> addToCart;

    @AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement cart;

    @AndroidFindBy(id="com.androidsample.generalstore:id/productName")
    private List<WebElement> productNames;

    @AndroidFindBy(id="com.androidsample.generalstore:id/productAddCart")
    private List<WebElement> addToCartButtons;



    //Actions

    public void addItemToCartByName(String name)
    {
        for(int i=0; i<productNames.size(); i++)
        {
            String productName = productNames.get(i).getText();

            if(productName.equalsIgnoreCase(name))
            {
                addToCartButtons.get(i).click();
                break;
            }
        }
    }

    public String getProductName(){
        return productNames.get(0).getText();
    }


    public CartPage goToCartPage() {
        cart.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")), "text", "Cart"));
        return new CartPage(driver);
    }



}
