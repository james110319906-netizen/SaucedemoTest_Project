package Action;

import UI.ChecKoutOverviewPageUI;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CheckoutOverviewPageAction {
    private WebDriver driver;

    public CheckoutOverviewPageAction(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.findElement(ChecKoutOverviewPageUI.PAGE_TITLE).getText();
    }

    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        List<WebElement> elements = driver.findElements(ChecKoutOverviewPageUI.ITEM_NAME);
        for (WebElement el : elements) {
            names.add(el.getText());
        }
        return names;
    }

    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();
        List<WebElement> elements = driver.findElements(ChecKoutOverviewPageUI.ITEM_PRICE);
        for (WebElement el : elements) {
            String priceText = el.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }

    public String getPaymentInformation() {
        return driver.findElement(ChecKoutOverviewPageUI.PAYMENT_INFO_VALUE).getText();
    }

    public String getShippingInformation() {
        return driver.findElement(ChecKoutOverviewPageUI.SHIPPING_INFO_VALUE).getText();
    }

    public double getItemTotal() {
        String text = driver.findElement(ChecKoutOverviewPageUI.ITEM_TOTAL_LABEL).getText().replace("Item total: $", "");
        return Double.parseDouble(text);
    }

    public double getTax() {
        String text = driver.findElement(ChecKoutOverviewPageUI.TAX_LABEL).getText().replace("Tax: $", "");
        return Double.parseDouble(text);
    }

    public double getTotalPrice() {
        String text = driver.findElement(ChecKoutOverviewPageUI.TOTAL_LABEL).getText().replace("Total: $", "");
        return Double.parseDouble(text);
    }

    public void clickCancel() {
        driver.findElement(ChecKoutOverviewPageUI.CANCEL_BUTTON).click();
    }

    public void clickFinish() {
        driver.findElement(ChecKoutOverviewPageUI.FINISH_BUTTON).click();
    }
}
