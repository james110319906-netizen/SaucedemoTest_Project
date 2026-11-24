package Action;

import UI.SauceDemoLoginUI;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

public class SauceDemoLoginAction {
    WebDriver driver;
    public SauceDemoLoginAction(WebDriver driver){this.driver =driver;}
    public void enterUsername(String username){driver.findElement(SauceDemoLoginUI.USERNAME_FIELD).sendKeys(username);}
    public void enterPassword(String password){driver.findElement(SauceDemoLoginUI.PASSWORD_FIELD).sendKeys(password);}
    public void clickLogin() { driver.findElement(SauceDemoLoginUI.LOGIN_BUTTON).click();}
    public  void login(String username, String passsword){
        enterUsername(username);
        enterPassword(passsword);
        clickLogin();
    }


    public boolean isLogoDisplayed() {
        return driver.findElement(SauceDemoLoginUI.APP_LOGO).isDisplayed();
    }

    public int getInventoryItemCount() {
        return driver.findElements(SauceDemoLoginUI.INVENTORY_ITEM).size();
    }

    public boolean isErrorMessage(){
        return driver.findElement(SauceDemoLoginUI.ERROR_MESSAGE).isDisplayed();
    }
    public String getErrorMessage() {
        return driver.findElement(SauceDemoLoginUI.ERROR_MESSAGE).getText();
    }

}