package Untils;

import Action.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class CheckoutCompleteHook {
    protected WebDriver driver;
    private SauceDemoLoginAction loginPage;
    private InventoryPageAction inventoryPage;
    private YourCartPageAction yourCartPage;
    private CheckoutInformationPageAction checkoutInformationPage;
    private CheckoutOverviewPageAction checkoutOverviewPage;
    @BeforeMethod
    public  void setUP() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--guest");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://saucedemo.com");

        loginPage = new SauceDemoLoginAction(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        inventoryPage = new InventoryPageAction(driver);
        inventoryPage.addMultipleProductsToCart(
                "Sauce Labs Bike Light",
                "Sauce Labs Backpack",
                "Sauce Labs Bolt T-Shirt");
        inventoryPage.clickCartIcon();

        yourCartPage = new YourCartPageAction(driver);
        yourCartPage.clickCheckoutButton();

        checkoutInformationPage = new CheckoutInformationPageAction(driver);
        checkoutInformationPage.enterFirstName("test");
        checkoutInformationPage.enterLastName("info");
        checkoutInformationPage.enterPostalCode("1000");
        checkoutInformationPage.clickContinue();

        checkoutOverviewPage = new CheckoutOverviewPageAction(driver);
        checkoutOverviewPage.clickFinish();
    }

    @AfterMethod
    public void tearDown(){
        if (driver !=null){
            driver.quit();
        }
    }
}
