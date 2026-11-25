package Feature;

import Action.CheckoutCompletePageAction;
import Untils.CheckoutCompleteHook;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutCompletePageTest extends CheckoutCompleteHook {
    CheckoutCompletePageAction completePage;

    @Test(priority = 1, description = "Kiểm tra thông báo đặt hàng thành công")
    public void verifyOrderCompleteSuccess() {
        completePage = new CheckoutCompletePageAction(driver);

        Assert.assertEquals(completePage.getPageTitle(), "Checkout: Complete!", "Sai tiêu đề trang!");
        Assert.assertTrue(completePage.isPonyExpressImageDisplayed(), "Không hiển thị icon hoàn tất!");
        Assert.assertEquals(completePage.getCompleteHeader(), "Thank you for your order!", "Sai nội dung header!");

        String expectedText = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";
        Assert.assertEquals(completePage.getCompleteText(), expectedText, "Sai nội dung mô tả!");
    }

    @Test(priority = 2, description = "Kiểm tra nút Generate PDF order")
    public void verifyGeneratePdfOrderButton() {
        completePage = new CheckoutCompletePageAction(driver);

        Assert.assertTrue(completePage.isGeneratePdfButtonDisplayed(), "Không hiển thị nút Generate PDF order!");
        Assert.assertTrue(completePage.isGeneratePdfButtonEnabled(), "Nút Generate PDF order bị vô hiệu hóa!");

        Assert.assertEquals(completePage.getGeneratePdfButtonText(), "Generate PDF order", "Sai tên nút!");

        completePage.clickGeneratePdfButton();
    }

    @Test(priority = 3, description = "Kiểm tra nút Back Home quay về trang sản phẩm")
    public void verifyBackHomeButton() {
        completePage = new CheckoutCompletePageAction(driver);
        completePage.clickBackHomeButton();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Không điều hướng về trang sản phẩm!");
    }
}
