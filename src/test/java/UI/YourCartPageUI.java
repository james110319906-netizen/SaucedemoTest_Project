package UI;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.By;

public class YourCartPageUI {
    public static final String PAGE_TITLE = "Your Cart";
    public static final String CART_QLT_LABLE = "QTY";
    public static final String CART_DESC_LABLE = "Description";

    public static final By PAGE_TITLE_LOCATOR = By.xpath("//span[@class='title']");
    public static final By CART_QTY_LABEL_LOCATOR = By.xpath("//div[@class='cart_quantity_label']");
    public static final By CART_DESC_LABEL_LOCATOR = By.xpath("//div[@class='cart_desc_label']");

    public static final By CART_ITEMS = By.xpath("//div[@class='cart_item']");
    public static final By CART_ITEM_QUANTITIES = By.xpath("//div[@class='cart_quantity']");

    public static final By INVENTORY_ITEM_NAME = By.xpath("//div[@class='inventory_item_name']");
    public static final By INVENTORY_ITEM_PRICE = By.xpath("//div[@class='inventory_item_price']");

    public static final By SHOPPING_CART_BADGE = By.className("shopping_cart_badge");
    public static final By SHOPPING_CART_LINK_BTN = By.xpath("//a[@class='shopping_cart_link']");

    public static @NonNull By getRemoveButtonByProductName(@NonNull String productName) {
        String formattedName = productName.toLowerCase().replace(" ", "-");
        return By.id("remove-" + formattedName);
    }

    public static By getProductPriceByName(String productName) {
        return By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='cart_item_label']//div[@class='inventory_item_price']");
    }

    public static final By CONTINUE_SHOPPING_BTN = By.id("continue-shopping");
    public static final By CHECKOUT_BTN = By.id("checkout");
}
