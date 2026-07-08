package pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class LoginPage {
    WebDriver driver;
    @FindBy(id="login-id") WebElement txtUserName;
    @FindBy(id="login-password") WebElement txtPassword;
    @FindBy(id="login-submit") WebElement btnLogin;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public void setUserName(String uname) { txtUserName.sendKeys(uname); }
    public void setPassword(String pwd) { txtPassword.sendKeys(pwd); }
    public void clickLogin() { btnLogin.click(); }
}