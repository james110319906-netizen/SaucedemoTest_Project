package Feature;

import Action.YourCartPageAction;
import UI.YourCartPageUI;
import Untils.YourCartPageHook;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class YourCartPageTest extends YourCartPageHook {
    private YourCartPageAction yourCartPage;

    @BeforeMethod
    public void initPage() {
        yourCartPage = new YourCartPageAction(driver);
    }

    @Test(priority = 1, description = "Kiểm tra tiêu đề màn hình Your Cart và các nhãn QTY, Description")
    public void verifyCartPageTitleAndLabels() {
        String actualTitle = yourCartPage.getPageTitleText();
        Assert.assertEquals(actualTitle, YourCartPageUI.PAGE_TITLE,
                "Title màn hình giỏ hàng không chính xác!");

        String actualQtyLabel = yourCartPage.getCartQtyLabelText();
        Assert.assertEquals(actualQtyLabel, YourCartPageUI.CART_QLT_LABLE,
                "Label QTY không chính xác!");

        String actualDescLabel = yourCartPage.getCartDescLabelText();
        Assert.assertEquals(actualDescLabel, YourCartPageUI.CART_DESC_LABLE,
                "Label Description không chính xác!");
    }

    @Test(priority = 2, description = "Kiểm tra số lượng sản phẩm hiển thị trên màn hình khớp với icon giỏ hàng")
    public void verifyDisplayedProductQuantityMatchesCartBadge() {
        int actualTotalQty = yourCartPage.getTotalProductQuantity();

        int expectedBadgeCount = Integer.parseInt(yourCartPage.getCartBadgeCount());

        Assert.assertEquals(actualTotalQty, expectedBadgeCount,
                "Số lượng sản phẩm hiển thị trong giỏ hàng không khớp với số trên icon giỏ hàng!");
    }

    @Test(priority = 3, description = "Kiểm tra thông tin 3 sản phẩm hiển thị đúng như trong giỏ hàng")
    public void verifyCartItemsInformation() {
        Assert.assertEquals(yourCartPage.getCartBadgeCount(), "3");

        List<String> productNames = yourCartPage.getAllProductNamesInCart();
        System.out.println("Danh sách sản phẩm lấy được: " + productNames);

        Assert.assertTrue(productNames.contains("Sauce Labs Backpack"), "Thiếu Sauce Labs Backpack");
        Assert.assertTrue(productNames.contains("Sauce Labs Bike Light"), "Thiếu Sauce Labs Bike Light");
        Assert.assertTrue(productNames.contains("Sauce Labs Bolt T-Shirt"), "Thiếu Sauce Labs Bolt T-Shirt");

        Assert.assertEquals(yourCartPage.getProductPrice("Sauce Labs Backpack"), "$29.99");
        Assert.assertEquals(yourCartPage.getProductPrice("Sauce Labs Bike Light"), "$9.99");
        Assert.assertEquals(yourCartPage.getProductPrice("Sauce Labs Bolt T-Shirt"), "$15.99");
    }

    @Test(priority = 4, description = "Kiểm tra chức năng xóa 1 sản phẩm khỏi giỏ hàng")
    public void verifyRemoveProductFromCart() {
        yourCartPage.clickRemoveProduct("Sauce Labs Bike Light");
        Assert.assertEquals(yourCartPage.getCartBadgeCount(), "2");
        List<String> remainingProducts = yourCartPage.getAllProductNamesInCart();
        Assert.assertFalse(remainingProducts.contains("Sauce Labs Bike Light"));
    }

    @Test(priority = 5, description = "Kiểm tra nút Continue Shopping điều hướng về trang danh sách sản phẩm")
    public void verifyContinueShoppingButton() {
        yourCartPage.clickContinueShoppingButton();
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory.html"),
                "Không quay lại trang danh sách sản phẩm sau khi nhấn Continue Shopping!");
    }

    @Test(priority = 6, description = "Kiểm tra nút Checkout chuyển sang trang thanh toán")
    public void verifyCheckoutNavigation() {
        yourCartPage.clickCheckoutButton();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one.html"),
                "Không điều hướng sang trang Checkout Step One!");
    }
}
