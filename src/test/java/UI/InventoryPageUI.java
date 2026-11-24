package UI;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.By;

public class InventoryPageUI {
    // Header & Menu
    public static final By PAGE_TITLE = By.className("title");
    public static final By MENU_BTN = By.id("react-burger-menu-btn");
    public static final By LOGOUT_LINK = By.id("logout_sidebar_link");
    public static final By RESET_APP_STATE_LINK = By.id("reset_sidebar_link");
    public static final By ALL_ITEMS_LINK = By.id("inventory_sidebar_link");
    public static final By DYNAMIC_CATALOG_LINK = By.xpath("//a[contains(text(),'Dynamic Catalog')]");
    public static final By ABOUT_LINK = By.id("about_sidebar_link");
    public static final By CLOSE_MENU_BTN = By.id("react-burger-cross-btn");

    // Giỏ hàng (Cart)
    public static final By SHOPPING_CART_BADGE = By.className("shopping_cart_badge");
    public static final By SHOPPING_CART_LINK_BTN = By.xpath("//a[@class='shopping_cart_link']");

    // Bộ lọc sắp xếp (Sort Dropdown)
    public static final By PRODUCT_SORT_DROPDOWN = By.xpath("//select[@class='product_sort_container']");

    // Danh sách sản phẩm
    public static final By INVENTORY_ITEM_NAME = By.xpath("//div[@class='inventory_item_name ']");
    public static final By INVENTORY_ITEM_PRICE = By.xpath("//div[@class='inventory_item_price']");
    public static final By INVENTORY_ITEM_DESC = By.xpath("//div[@class='inventory_item_desc']");
    public static final By INVENTORY_ITEM_IMAGE = By.xpath("//div[@class='inventory_item_img']");

    // Other link/button
    public static final By TWITTER_LINK = By.cssSelector(".social_twitter a");
    public static final By FACEBOOK_LINK = By.cssSelector(".social_facebook a");
    public static final By LINKEDIN_LINK = By.cssSelector(".social_linkedin a");
    public static final By FOOTER_COPY_TEXT = By.className("footer_copy");

    public static final By CART_PAGE_TITLE = By.className("title");

    // Nút Add to cart & Remove động theo tên sản phẩm
    public static @NonNull By getAddToCartButtonByProductName(@NonNull String productName) {
        String formattedName = productName.toLowerCase().replace(" ", "-");
        return By.id("add-to-cart-" + formattedName);
    }

    public static @NonNull By getRemoveButtonByProductName(@NonNull String productName) {
        String formattedName = productName.toLowerCase().replace(" ", "-");
        return By.id("remove-" + formattedName);
    }

}
