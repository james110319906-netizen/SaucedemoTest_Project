package Feature;

import Action.SauceDemoLoginAction;
import Untils.ExcelUntils;
import Untils.Hook;
import org.jspecify.annotations.NonNull;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class SauceDemoLogin extends Hook {
    private static final String EXCEL_FILE = "dataLogin.xlsx";
    private static final String SHEET_NAME = "Sheet1";
    private static final String INVENTORY_URL = "https://www.saucedemo.com/inventory.html";
    SauceDemoLoginAction loginPage;
    @BeforeMethod
    public void setupPage() {
        loginPage = new SauceDemoLoginAction(driver);
    }
    //DATA-DRIVEN: đọc dữ liệu từ Excel
    @DataProvider(name = "Sheet1")
    public Object[][] Sheet1() {
        List<Map<String, String>> rows = ExcelUntils.getExcelData(EXCEL_FILE, SHEET_NAME);
        Object[][] data = new Object[rows.size()][1];
        for (int i = 0; i < rows.size(); i++) {
            data[i][0] = rows.get(i);
        }
        return data;
    }
    @Test(dataProvider = "Sheet1")
    public void SauceLoginTest(@NonNull Map<String, String> testData) {
        String username = testData.get("Username");
        String password = testData.get("Password");
        String expectedResult = testData.get("ExpectedResult");
        String expectedMessage = testData.get("ExpectedMessage");
        System.out.println("=== Chạy " + testData.get("TestCaseID") + " với user [" + username + "]");
        //POM: thao tác qua Page Object
        loginPage.login(username, password);
        //POM: kiểm tra kết quả qua Page Object
        if ("pass".equalsIgnoreCase(expectedResult)) {
            Assert.assertEquals(driver.getCurrentUrl(), INVENTORY_URL, "Login thất bại ngoài mong đợi!");
            Assert.assertTrue(loginPage.isLogoDisplayed(), "Logo không hiển thị!");
            Assert.assertTrue(loginPage.getInventoryItemCount() > 0, "Không có sản phẩm nào!");
        } else if ("fail".equalsIgnoreCase(expectedResult)) {
            Assert.assertTrue(loginPage.isErrorMessage(), "Không hiển thị thông báo lỗi!");
            Assert.assertTrue(loginPage.getErrorMessage().contains(expectedMessage),
                    "Thông báo lỗi không đúng: " + loginPage.getErrorMessage());
        } else {
            Assert.fail("ExpectedResult trong Excel phải là 'pass' hoặc 'fail'");
        }
    }
}