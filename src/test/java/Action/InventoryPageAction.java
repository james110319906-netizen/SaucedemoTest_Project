package Action;

import UI.InventoryPageUI;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class InventoryPageAction {
    private WebDriver driver;
    private WebDriverWait wait;
    private String productName;

    public InventoryPageAction(WebDriver driver){
        this.driver =driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //1.Thao tac voi gio hang
    public void clickAddToCart(String productName) {
        wait.until(ExpectedConditions.elementToBeClickable(
                InventoryPageUI.getAddToCartButtonByProductName(productName))).click();
    }

    public void addProductToCartByName(String productName) {
        if (productName == null || productName.isEmpty()) {
            throw new IllegalArgumentException("Tên sản phẩm không được để trống hoặc null");
        }
        String formattedName = productName.toLowerCase().replace(" ", "-");
        By addToCartBtn = By.id("add-to-cart-" + formattedName);
        driver.findElement(addToCartBtn).click();
    }

    public void addMultipleProductsToCart(String... productNames) {
        for (String name : productNames) {
            addProductToCartByName(name);
        }
    }

    public void clickRemoveProduct(String productName) {
        wait.until(ExpectedConditions.elementToBeClickable(
                InventoryPageUI.getRemoveButtonByProductName(productName))).click();
    }

    public boolean isRemoveButtonDisplayed(String productName) {
        return driver.findElement(InventoryPageUI.getRemoveButtonByProductName(productName)).isDisplayed();
    }

    public int getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(InventoryPageUI.SHOPPING_CART_BADGE);
        if (badges.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(badges.get(0).getText());
    }
    public void clickCartLinkButton(){
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPageUI.SHOPPING_CART_LINK_BTN)).click();
    }

    // 2. Thao tác sắp xếp (Sort)
    public void selectSortOption(String visibleText) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(InventoryPageUI.PRODUCT_SORT_DROPDOWN));
        Select select = new Select(dropdown);
        select.selectByVisibleText(visibleText);
    }

    public List<String> getAllProductNames() {
        List<WebElement> elements = driver.findElements(InventoryPageUI.INVENTORY_ITEM_NAME);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText());
        }
        return names;
    }

    public List<Double> getAllProductPrices() {
        List<WebElement> priceElements = driver.findElements(InventoryPageUI.INVENTORY_ITEM_PRICE);
        List<Double> prices = new ArrayList<>();
        for (WebElement el : priceElements) {
            prices.add(Double.parseDouble(el.getText().replace("$", "")));
        }
        return prices;
    }

    // 3. Thao tác Menu bên trái
    private void openMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPageUI.MENU_BTN)).click();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    public void clickAllItems() {
        openMenu();
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPageUI.ALL_ITEMS_LINK)).click();
    }

    public void clickDynamicCatalog() {
        openMenu();
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPageUI.DYNAMIC_CATALOG_LINK)).click();
    }

    public void clickAbout() {
        openMenu();
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPageUI.ABOUT_LINK)).click();
    }

    public void closeMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPageUI.CLOSE_MENU_BTN)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(InventoryPageUI.CLOSE_MENU_BTN));
    }

    public boolean isMenuDisplayed() {
        return driver.findElement(InventoryPageUI.CLOSE_MENU_BTN).isDisplayed();
    }


    public void clickResetAppState() {
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPageUI.MENU_BTN)).click();

        WebElement resetBtn = wait.until(ExpectedConditions.presenceOfElementLocated(InventoryPageUI.RESET_APP_STATE_LINK));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", resetBtn);

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("shopping_cart_badge")));
    }
    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPageUI.MENU_BTN)).click();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(InventoryPageUI.LOGOUT_LINK));
        logoutBtn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
    }

    // Hàm dùng chung để bấm link mạng xã hội, chuyển sang tab mới và trả về URL của tab đó
    private String clickSocialLinkAndGetNewTabUrl(By locator) {
        String originalWindow = driver.getWindowHandle();

        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);
        link.click();

        // Chờ mở tab thứ 2
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        String newTabUrl = driver.getCurrentUrl();

        driver.close();
        driver.switchTo().window(originalWindow);

        return newTabUrl;
    }

    public String clickTwitterAndGetUrl() {
        return clickSocialLinkAndGetNewTabUrl(InventoryPageUI.TWITTER_LINK);
    }

    public String clickFacebookAndGetUrl() {
        return clickSocialLinkAndGetNewTabUrl(InventoryPageUI.FACEBOOK_LINK);
    }

    public String clickLinkedInAndGetUrl() {
        return clickSocialLinkAndGetNewTabUrl(InventoryPageUI.LINKEDIN_LINK);
    }

    public String getFooterCopyText() {
        WebElement footer = wait.until(ExpectedConditions.visibilityOfElementLocated(InventoryPageUI.FOOTER_COPY_TEXT));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", footer);
        return footer.getText();
    }

    public void clickCartIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(InventoryPageUI.SHOPPING_CART_LINK_BTN)).click();
        wait.until(ExpectedConditions.urlContains("cart.html"));
    }

    // Lấy tiêu đề trang giỏ hàng ("Your Cart")
    public String getCartPageTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.ignoring(StaleElementReferenceException.class)
                .until(ExpectedConditions.visibilityOfElementLocated(InventoryPageUI.CART_PAGE_TITLE))
                .getText();
    }

}
