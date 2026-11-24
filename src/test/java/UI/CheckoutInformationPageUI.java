package UI;

import org.openqa.selenium.By;

public class CheckoutInformationPageUI {
    //public static final By PAGE_TITLE = "Checkout: Your Information";
    public static final By PAGE_TITLE_LOCATOR = By.xpath("//span[@class='title']");
    public static final By FIRST_NAME_FIELD = By.id("first-name");
    public static final By LAST_NAME_FIELD = By.id("last-name");
    public static final By ZIP_CODE_FIELD = By.id("postal-code");
    public static final By CANCEL_BTN = By.id("cancel");
    public static final By CONTINUE_BTN = By.id("continue");
    public static final By ERROR_MESSAGE = By.xpath("//h3[@data-test='error']");
}
