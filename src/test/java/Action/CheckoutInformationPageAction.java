package Action;

import UI.CheckoutInformationPageUI;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutInformationPageAction {
    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutInformationPageAction(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CheckoutInformationPageUI.FIRST_NAME_FIELD)).clear();
        if (firstName != null && !firstName.isEmpty()) {
            driver.findElement(CheckoutInformationPageUI.FIRST_NAME_FIELD).sendKeys(firstName);
        }
    }

    public void enterLastName(String lastName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CheckoutInformationPageUI.LAST_NAME_FIELD)).clear();
        if (lastName != null && !lastName.isEmpty()) {
            driver.findElement(CheckoutInformationPageUI.LAST_NAME_FIELD).sendKeys(lastName);
        }
    }

    public void enterPostalCode(String postalCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CheckoutInformationPageUI.ZIP_CODE_FIELD)).clear();
        if (postalCode != null && !postalCode.isEmpty()) {
            driver.findElement(CheckoutInformationPageUI.ZIP_CODE_FIELD).sendKeys(postalCode);
        }
    }

    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(CheckoutInformationPageUI.CONTINUE_BTN)).click();
    }

    public void clickCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(CheckoutInformationPageUI.CANCEL_BTN)).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(CheckoutInformationPageUI.ERROR_MESSAGE)).getText().trim();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
