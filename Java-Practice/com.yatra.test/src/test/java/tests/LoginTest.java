package tests;
import org.testng.annotations.*;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.DriverManager;
import utils.ExtentManager;
import com.aventstack.extentreports.*;

public class LoginTest {
    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    @BeforeClass
    public void setup() throws IOException {
        driver = DriverManager.getDriver();
        driver.get("https://www.yatra.com/");
        extent = ExtentManager.getReport();
    }

    @Test
    public void loginTest() {
        test = extent.createTest("Login Test");
        LoginPage lp = new LoginPage(driver);
        lp.setUserName("yourEmail@example.com");
        lp.setPassword("yourPassword");
        lp.clickLogin();
        test.pass("Login executed successfully");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
        extent.flush();
    }
}