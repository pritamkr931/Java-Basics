package Selenium_java;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locators2 {

	public static void main(String[] args) throws Exception {
		
		String name = "Pritam";
		System.setProperty("webdriver.chrome.driver", "D:\\Pritam\\Softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		String password = getPassword(driver);
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys(name);
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys(password);
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
		
		System.out.println(driver.findElement(By.xpath("//div[@class='login-container']/h2")).getText());
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='login-container']/h2")).getText(), "Hello " +name+",");
		System.out.println(driver.findElement(By.xpath("//div/h1")).getText());
		System.out.println(driver.findElement(By.xpath("//div/p")).getText());
		
		Assert.assertEquals(driver.findElement(By.xpath("//div/p")).getText(), "You are successfully logged in.");
		
		driver.findElement(By.xpath("//*[text()='Log Out']")).click();
	
		driver.quit();
	}
	
	public static String getPassword(WebDriver driver) throws Exception {
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
	
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		
		String PasswordText = driver.findElement(By.cssSelector("form p")).getText();
		//Please use temporary password 'rahulshettyacademy' to Login.
		
		String[] PassHalf = PasswordText.split("'");
		//0th index = Please use temporary password 
		//1st index = rahulshettyacademy' to Login.
		
		String[] FinalPass = PassHalf[1].split("'");
		
		String password = FinalPass[0];
		return password;
	}
}
