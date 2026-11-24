package Feature;

import Action.CheckoutInformationPageAction;
import Untils.CheckoutInfoHook;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutInformationPageTest extends CheckoutInfoHook {
    private CheckoutInformationPageAction checkoutInfoPage;

    @BeforeMethod
    public void initPage() {
        checkoutInfoPage = new CheckoutInformationPageAction(driver);
    }

    @Test(priority = 1, description = "Failed: Bỏ trống tất cả các trường")
    public void verifyEmptyAllFields() {
        checkoutInfoPage.fillCheckoutInformation("", "", "");
        checkoutInfoPage.clickContinue();
        Assert.assertEquals(checkoutInfoPage.getErrorMessage(), "Error: First Name is required");
    }

    @Test(priority = 2, description = "Failed: Bỏ trống First Name")
    public void verifyEmptyFirstName() {
        checkoutInfoPage.fillCheckoutInformation("", "Nguyen", "100000");
        checkoutInfoPage.clickContinue();
        Assert.assertEquals(checkoutInfoPage.getErrorMessage(), "Error: First Name is required");
    }

    @Test(priority = 3, description = "Failed: Bỏ trống Last Name")
    public void verifyEmptyLastName() {
        checkoutInfoPage.fillCheckoutInformation("An", "", "100000");
        checkoutInfoPage.clickContinue();
        Assert.assertEquals(checkoutInfoPage.getErrorMessage(), "Error: Last Name is required");
    }

    @Test(priority = 4, description = "Failed: Bỏ trống Zip/Postal Code")
    public void verifyEmptyPostalCode() {
        checkoutInfoPage.fillCheckoutInformation("An", "Nguyen", "");
        checkoutInfoPage.clickContinue();
        Assert.assertEquals(checkoutInfoPage.getErrorMessage(), "Error: Postal Code is required");
    }

    @Test(priority = 5, description = "Valid: Nhập đầy đủ thông tin hợp lệ và chuyển sang bước 2")
    public void verifyValidCheckoutInformation() {
        checkoutInfoPage.fillCheckoutInformation("An", "Nguyen", "100000");
        checkoutInfoPage.clickContinue();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two.html"));
    }

    @Test(priority = 6, description = "Kiểm tra nút Cancel quay lại trang giỏ hàng")
    public void verifyCancelButton() {
        checkoutInfoPage.clickCancel();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"));
    }
}
