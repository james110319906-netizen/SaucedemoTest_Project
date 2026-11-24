package Feature;

import Action.InventoryPageAction;
import Action.SauceDemoLoginAction;
import Untils.Hook;
import Untils.InventoryHook;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryPageTest extends InventoryHook {
    private InventoryPageAction inventoryPage;

    @BeforeMethod
    public void BeforeTest() {
        inventoryPage = new InventoryPageAction(driver);
    }

    @Test(priority = 1, description = "Kiểm tra mở rộng mục Dynamic Catalog trên menu")
    public void testDynamicCatalogMenu() {
        inventoryPage.clickDynamicCatalog();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }
    @Test(priority = 2, description = "Kiểm tra điều hướng sang trang About từ menu")
    public void testAboutFromMenu() {
        inventoryPage.clickAbout();
        Assert.assertEquals(driver.getCurrentUrl(), "https://saucelabs.com/", "Không điều hướng sang trang Sauce Labs About!");
    }

    @Test(priority = 3, description = "Kiểm tra chức năng Logout từ menu")
    public void testLogoutFromMenu() {
        inventoryPage.clickLogout();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/", "Chưa điều hướng về trang Login");
    }

    @Test(priority = 4, description = "Kiểm tra mở và đóng menu bằng nút X")
    public void testOpenAndCloseMenu() {
        inventoryPage.clickAllItems(); // Mở menu và bấm All Items (vẫn giữ ở trang inventory)
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "Sai trang All Items!");

        inventoryPage.closeMenu();
        Assert.assertFalse(inventoryPage.isMenuDisplayed(), "Menu chưa được đóng lại!");
    }

    @Test(priority = 5, description = "Kiểm tra chức năng Reset App State trong menu")
    public void testResetAppState() {
        inventoryPage.clickAddToCart("Sauce Labs Backpack");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1);

        inventoryPage.clickResetAppState();

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 0, "Giỏ hàng chưa được reset về 0");
    }

    @Test(priority = 6, description = "Kiểm tra sắp xếp sản phẩm theo tên từ A đến Z")
    public void testSortNameAToZ() {
        inventoryPage.selectSortOption("Name (A to Z)");
        List<String> actualNames = inventoryPage.getAllProductNames();

        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames);

        Assert.assertEquals(actualNames, expectedNames, "Danh sách không sắp xếp đúng từ A đến Z!");
    }

    @Test(priority = 7, description = "Kiểm tra sắp xếp sản phẩm theo tên từ Z đến A")
    public void testSortNameZToA() {
        inventoryPage.selectSortOption("Name (Z to A)");
        List<String> actualNames = inventoryPage.getAllProductNames();

        List<String> expectedNames = new ArrayList<>(actualNames);
        expectedNames.sort(Collections.reverseOrder());

        Assert.assertEquals(actualNames, expectedNames, "Danh sách không sắp xếp đúng từ Z đến A!");
    }

    @Test(priority = 8, description = "Kiểm tra chức năng sắp xếp giá từ thấp đến cao")
    public void testSortPriceLowToHigh() {
        inventoryPage.selectSortOption("Price (low to high)");

        List<Double> actualPrices = inventoryPage.getAllProductPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);

        Assert.assertEquals(actualPrices, expectedPrices, "Danh sách giá chưa được sắp xếp tăng dần");
    }

    @Test(priority = 9, description = "Kiểm tra sắp xếp sản phẩm theo giá từ cao đến thấp")
    public void testSortPriceHighToLow() {
        inventoryPage.selectSortOption("Price (high to low)");
        List<Double> actualPrices = inventoryPage.getAllProductPrices();

        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        expectedPrices.sort(Collections.reverseOrder());

        Assert.assertEquals(actualPrices, expectedPrices, "Danh sách không sắp xếp đúng giá từ cao đến thấp!");
    }

    @Test(priority = 10, description = "Kiểm tra thêm và xóa sản phẩm khỏi giỏ hàng")
    public void testAddAndRemoveProduct() {
        String backpack = "Sauce Labs Backpack";
        String bikeLight = "Sauce Labs Bike Light";

        inventoryPage.clickAddToCart(backpack);
        inventoryPage.clickAddToCart(bikeLight);
        Assert.assertTrue(inventoryPage.isRemoveButtonDisplayed(backpack), "Nút Remove của Backpack không hiển thị");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 2, "Số lượng giỏ hàng phải là 2");

        inventoryPage.clickRemoveProduct(backpack);
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1, "Số lượng giỏ hàng phải giảm về 1");
    }

    @Test(priority = 11, description = "Kiểm tra nội dung chữ bản quyền ở Footer")
    public void testFooterCopyrightText() {
        String actualText = inventoryPage.getFooterCopyText();
        Assert.assertTrue(actualText.contains("Sauce Labs. All Rights Reserved. Terms of Service | Privacy Policy"),
                "Sai nội dung bản quyền ở Footer!");
    }

    @Test(priority = 12, description = "Kiểm tra bấm icon Cart chuyển sang màn hình Giỏ hàng")
    public void testNavigateToCartPage() {
        inventoryPage.clickCartIcon();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html", "Không chuyển sang URL trang giỏ hàng!");
        Assert.assertEquals(inventoryPage.getCartPageTitle(), "Your Cart", "Sai tiêu đề trang giỏ hàng!");
    }
}
