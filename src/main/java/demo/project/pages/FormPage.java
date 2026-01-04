package demo.project.pages;

import demo.project.utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class FormPage extends AndroidActions {

    AndroidDriver driver;

    public FormPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // Locators

    @AndroidFindBy(id = "com.androidsample.generalstore:id/nameField")
    private WebElement nameField;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text='Male']")
    private WebElement maleOption;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text='Female']")
    private WebElement femaleOption;

    @AndroidFindBy(id = "android:id/text1")
    private WebElement countrySelection;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
    private WebElement shopButton;

    @AndroidFindBy(xpath = "//android.widget.Toast[1]")
    private WebElement toastMessage;


    //Actions
    public FormPage setNameField(String name) {
        nameField.sendKeys(name);
        driver.hideKeyboard();
        return this;
    }

    public FormPage setGender(String gender)
    {
        if (gender.contains("male"))
            maleOption.click();
        else
            femaleOption.click();

        return this;
    }

    public FormPage setCountrySelection(String countryName)

    {
        countrySelection.click();
        scrollToText(countryName);
        driver.findElement(By.xpath("//android.widget.TextView[@text='"+countryName+"']")).click();
        return this;
    }

    public ProductPage submitForm()
    {
        shopButton.click();
        return	new ProductPage(driver);

    }

    public String getToastMessage()
    {
        return toastMessage.getAttribute("name");
    }

}
