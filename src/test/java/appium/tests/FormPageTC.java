package appium.tests;

import demo.project.pages.FormPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormPageTC extends BaseTest {

    @Test(priority = 1)
    public void fillFormTestValidTC() {

        new FormPage(driver)
                .setNameField("Jane Doe")
                .setGender("Male")
                .setCountrySelection("Argentina")
                .submitForm();
    }

    @Test(priority = 2)
    public void fillFormTestInvalidTC() {

        new FormPage(driver)
                .setNameField("")
                .setGender("Female")
                .setCountrySelection("Argentina")
                .submitForm();
        FormPage formPage = new FormPage(driver);
        String toastMessage = formPage.getToastMessage();
        Assert.assertEquals(toastMessage, "Please enter your name");
    }
}
