package Selenium_java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assignment2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		
		System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
		
		WebElement checkbox = driver.findElement(By.id("checkBoxOption1"));
		
		checkbox.click();
		Assert.assertTrue((checkbox.isSelected()));
		
		checkbox.click();
		Assert.assertFalse((checkbox.isSelected()));
	}

}
