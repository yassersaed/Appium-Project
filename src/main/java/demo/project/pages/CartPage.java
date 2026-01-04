package demo.project.pages;

import demo.project.utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AndroidActions {

    AndroidDriver driver;

    public CartPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //Locators

    @AndroidFindBy(id="com.androidsample.generalstore:id/productPrice")
    public List<WebElement> productList;

    @AndroidFindBy(id="com.androidsample.generalstore:id/totalAmountLbl")
    public WebElement totalAmount;

    @AndroidFindBy(id="com.androidsample.generalstore:id/termsButton")
    public WebElement terms;

    @AndroidFindBy(id="android:id/button1")
    public WebElement acceptButton;

    @AndroidFindBy(id="com.androidsample.generalstore:id/btnProceed")
    public WebElement proceed;

    @AndroidFindBy(className="android.widget.CheckBox")
    public WebElement checkBox;


    //Actions

    public List<WebElement> getProductList()
    {

        return productList;
    }

    public double getProductsSum()
    {
        int count = productList.size();
        double totalSum =0;
        for(int i =0; i< count; i++)
        {
            String amountAsString =productList.get(i).getText();
            Double price = getFormattedAmount(amountAsString);
            totalSum = totalSum + price;  //160.97 + 120 =280.97

        }
        return totalSum;
    }

    public Double getTotalAmountDisplayed()
    {
        return getFormattedAmount(totalAmount.getText());
    }

    public CartPage acceptTermsAndConditions()
    {
        longPressAction(terms);
        acceptButton.click();
        return this;
    }

    public CartPage submitOrder()
    {
        checkBox.click();
        proceed.click();
        return this;
    }
}
