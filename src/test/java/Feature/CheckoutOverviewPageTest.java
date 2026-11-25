package Feature;

import Action.CheckoutOverviewPageAction;
import Untils.CheckoutOverviewHook;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

public class CheckoutOverviewPageTest extends CheckoutOverviewHook {
    private CheckoutOverviewPageAction overviewPage;

    @BeforeMethod
    public void initPage() {
        overviewPage = new CheckoutOverviewPageAction(driver);
    }

    @Test(priority = 1, description = "Kiểm tra Title và danh sách sản phẩm hiển thị")
    public void verifyOverviewItems() {

        Assert.assertEquals(overviewPage.getPageTitle(), "Checkout: Overview", "Sai tiêu đề trang!");

        List<String> expectedProducts = Arrays.asList("Sauce Labs Bike Light","Sauce Labs Backpack","Sauce Labs Bolt T-Shirt");
        List<String> actualProducts = overviewPage.getProductNames();
        Assert.assertEquals(actualProducts, expectedProducts, "Danh sách sản phẩm không khớp!");
    }

    @Test(priority = 2, description = "Kiểm tra thông tin Payment, Shipping và tính toán tổng tiền")
    public void verifyPaymentShippingAndTotal() {
        Assert.assertEquals(overviewPage.getPaymentInformation(), "SauceCard #31337");
        Assert.assertEquals(overviewPage.getShippingInformation(), "Free Pony Express Delivery!");

        double itemTotal = overviewPage.getItemTotal(); // 39.98
        double tax = overviewPage.getTax();             // 3.20
        double actualTotal = overviewPage.getTotalPrice(); // 43.18

        double sumOfItems = overviewPage.getProductPrices().stream().mapToDouble(Double::doubleValue).sum();
        Assert.assertEquals(itemTotal, sumOfItems, 0.01, "Item total tính sai so với giá từng món!");

        double expectedTotal = Math.round((itemTotal + tax) * 100.0) / 100.0;
        Assert.assertEquals(actualTotal, expectedTotal, 0.01, "Tổng tiền cuối cùng không chính xác!");
    }

    @Test(priority = 3, description = "Kiểm tra nút Cancel quay về trang Products")
    public void verifyCancelButton() {
        overviewPage.clickCancel();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Không điều hướng về trang Inventory khi bấm Cancel!");
    }

    @Test(priority = 4, description = "Kiểm tra nút Finish hoàn tất đơn hàng")
    public void verifyFinishButton() {
        overviewPage.clickFinish();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-complete.html"), "Không chuyển sang trang hoàn tất đơn hàng!");
    }
}
