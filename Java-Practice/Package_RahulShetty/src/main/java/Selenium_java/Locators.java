package Selenium_java;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;

public class Locators {

	public static void main(String[] args) {
		
		String name ="Pritam";
		System.setProperty("webdriver.chrome.driver", "D:\\Pritam\\Softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		// Defining wait time for the steps, which will take time to execute using implicit wait.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
		System.out.println(driver.getTitle());
		
		driver.findElement(By.id("inputUsername")).sendKeys(name);
		driver.findElement(By.name("inputPassword")).sendKeys("Library123");
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.className("signInBtn")).click();
		// Thread time for wait
		/*try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		
		//CssSelector Locator Type 1- having Class
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		//LinkText locator
		driver.findElement(By.linkText("Forgot your password?")).click();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//Xpath Locator
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys(name);
		
		//CssSelector Locator Type 3- Generic form, if there is no class and id present
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("pritam@kumar.com");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).clear();
		
		//Xpath using index 
		driver.findElement(By.xpath("//input[@type='text'][2]")).sendKeys("pritamkum@ar.com");
		driver.findElement(By.xpath("//input[@type='text'][3]")).sendKeys("9826547315");
		
		driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
		
		//Parent-child call in xpath
		System.out.println(driver.findElement(By.xpath("//form/p")).getText());
		
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys(name);
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
//		driver.findElement(By.id("chkboxOne")).click();
//		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
		driver.quit();
	}

	
}
