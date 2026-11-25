package UI;

import org.openqa.selenium.By;

public class CheckoutCompletePageUI {
    public static final By PAGE_TITLE = By.xpath("//span[@class='title']");
    public static final By PONY_EXPRESS_IMAGE = By.xpath("//img[@class='pony_express']");
    public static final By COMPLETE_HEADER = By.xpath("//h2[@class='complete-header']");
    public static final By COMPLETE_TEXT = By.xpath("//div[@class='complete-text']");
    public static final By BACK_HOME_BUTTON = By.id("back-to-products");
    public static final By GENERATE_PDF_BUTTON = By.xpath("//button[contains(text(),'Generate PDF order')]");
}
