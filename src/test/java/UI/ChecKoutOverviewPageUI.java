package UI;

import org.openqa.selenium.By;

public class ChecKoutOverviewPageUI {
    public static final By PAGE_TITLE = By.xpath("//span[contains(text(),'Checkout')]");

    public static final By CART_ITEMS = By.className("cart_item");
    public static final By ITEM_NAME = By.className("inventory_item_name");
    public static final By ITEM_PRICE = By.className("inventory_item_price");
    public static final By ITEM_QUANTITY = By.className("cart_quantity");

    public static final By SUMMARY_VALUE_LABELS = By.className("summary_value_label");
    public static final By PAYMENT_INFO_VALUE = By.xpath("//div[text()='Payment Information:']/following-sibling::div[1]");
    public static final By SHIPPING_INFO_VALUE = By.xpath("//div[text()='Shipping Information:']/following-sibling::div[1]");

    public static final By ITEM_TOTAL_LABEL = By.className("summary_subtotal_label");
    public static final By TAX_LABEL = By.className("summary_tax_label");
    public static final By TOTAL_LABEL = By.className("summary_total_label");

    public static final By CANCEL_BUTTON = By.id("cancel");
    public static final By FINISH_BUTTON = By.id("finish");
}
