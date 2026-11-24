package Action;

import UI.YourCartPageUI;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class YourCartPageAction {
    private WebDriver driver;
    private WebDriverWait wait;

    public YourCartPageAction(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isYourCartPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                YourCartPageUI.PAGE_TITLE_LOCATOR)).isDisplayed();
    }

    public String getPageTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                YourCartPageUI.PAGE_TITLE_LOCATOR)).getText();
    }

    public String getCartQtyLabelText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                YourCartPageUI.CART_QTY_LABEL_LOCATOR)).getText();
    }

    public String getCartDescLabelText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                YourCartPageUI.CART_DESC_LABEL_LOCATOR)).getText();
    }

    public int getDisplayedProductCount() {
        List<WebElement> items = driver.findElements(YourCartPageUI.CART_ITEMS);
        return items.size();
    }

    public int getTotalProductQuantity() {
        List<WebElement> qtyElements = driver.findElements(YourCartPageUI.CART_ITEM_QUANTITIES);
        int totalQty = 0;
        for (WebElement el : qtyElements) {
            totalQty += Integer.parseInt(el.getText().trim());
        }
        return totalQty;
    }

    public String getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(YourCartPageUI.SHOPPING_CART_BADGE);
        return badges.isEmpty() ? "0" : badges.get(0).getText();
    }

    public List<String> getAllProductNamesInCart() {
        List<WebElement> elements = driver.findElements(YourCartPageUI.INVENTORY_ITEM_NAME);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText());
        }
        return names;
    }

    public String getProductPrice(String productName) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                YourCartPageUI.getProductPriceByName(productName))).getText();
    }

    public void clickContinueShoppingButton() {
        wait.until(ExpectedConditions.elementToBeClickable(
                YourCartPageUI.CONTINUE_SHOPPING_BTN)).click();
    }

    public void clickCheckoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(
                YourCartPageUI.CHECKOUT_BTN)).click();
    }

    public void clickRemoveProduct(String productName) {
        wait.until(ExpectedConditions.elementToBeClickable(
                YourCartPageUI.getRemoveButtonByProductName(productName))).click();
    }

}
