package Selenium_part2_rahulshetty;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionDemo_ch89 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D://Pritam//Softwares//chromedriver-win64-149-54//chromedriver-win64//chromedriver.exe");
		WebDriver driver = new ChromeDriver();
//		WebDriverManager.firefoxdriver().setup();

        // Launch Firefox
//        WebDriver driver = new FirefoxDriver();
		driver.get("https://www.amazon.com/");
		Actions a = new Actions(driver);
		a.moveToElement(driver.findElement(By.cssSelector("div[id='nav-link-accountList']"))).build().perform();
		a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("MOBILE").doubleClick().build().perform();
		
		a.moveToElement(driver.findElement(By.cssSelector("div[id='nav-link-accountList']"))).contextClick().build().perform();
//		driver.close();
		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.xpath("//a[contains(text(),'Free ')]")).click();
		Set<String> windows = driver.getWindowHandles(); //[parentId, ChildId]
		Iterator<String> it = windows.iterator();
		String parentId = it.next();
		String childId = it.next();
		driver.switchTo().window(childId);
		System.out.println(driver.findElement(By.className("im-para red")).getText());
		driver.findElement(By.className("im-para red")).getText();
		String emailId = driver.findElement(By.className("im-para red")).getText().split("at")[1].trim().split(" ")[0];
		driver.switchTo().window(parentId);
		driver.findElement(By.id("username")).sendKeys(emailId);

	}

}
