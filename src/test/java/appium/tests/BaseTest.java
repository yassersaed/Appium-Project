package appium.tests;


import demo.project.pages.FormPage;
import demo.project.utils.AppiumUtils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

public class BaseTest{

	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	public FormPage formPage;

	
	@BeforeClass
	public void ConfigureAppium() throws IOException, URISyntaxException
	{
        // 1. Setup and Start the Appium Server Programmatically
        service = new AppiumServiceBuilder()
                .withAppiumJS(new File("C:\\Users\\Hossam\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();

        service.start();

		UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel 3a API 36.0");
        options.setApp("C:\\Users\\yasser\\Downloads\\Appium_Project\\src\\test\\java\\resources\\General-Store.apk");
          
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        formPage= new FormPage(driver);
	}

	
	@AfterClass
	public void tearDown()
	{
		driver.quit();   
	}
	
}