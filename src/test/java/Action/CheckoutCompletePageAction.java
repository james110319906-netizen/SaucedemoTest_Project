package Action;

import UI.CheckoutCompletePageUI;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutCompletePageAction {
    private WebDriver driver;

    public CheckoutCompletePageAction(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.findElement(CheckoutCompletePageUI.PAGE_TITLE).getText();
    }

    public boolean isPonyExpressImageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(CheckoutCompletePageUI.PONY_EXPRESS_IMAGE)).isDisplayed();
    }

    public String getCompleteHeader() {
        return driver.findElement(CheckoutCompletePageUI.COMPLETE_HEADER).getText();
    }

    public String getCompleteText() {
        return driver.findElement(CheckoutCompletePageUI.COMPLETE_TEXT).getText();
    }

    public boolean isGeneratePdfButtonDisplayed() {
        return driver.findElement(CheckoutCompletePageUI.GENERATE_PDF_BUTTON).isDisplayed();
    }

    public boolean isGeneratePdfButtonEnabled() {
        return driver.findElement(CheckoutCompletePageUI.GENERATE_PDF_BUTTON).isEnabled();
    }

    public String getGeneratePdfButtonText() {
        return driver.findElement(CheckoutCompletePageUI.GENERATE_PDF_BUTTON).getText();
    }

    public void clickGeneratePdfButton() {
        driver.findElement(CheckoutCompletePageUI.GENERATE_PDF_BUTTON).click();
    }

    public void clickBackHomeButton() {
        driver.findElement(CheckoutCompletePageUI.BACK_HOME_BUTTON).click();
    }
}
