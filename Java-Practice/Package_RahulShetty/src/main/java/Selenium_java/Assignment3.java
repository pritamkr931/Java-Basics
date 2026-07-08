package Selenium_java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Assignment3 {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		
		driver.findElement(By.name("name")).sendKeys("Pritam Kumar");
		
//		driver.findElement(By.cssSelector("input[name='email']")).sendKeys("kpritam@yahoo.com");  Line 15 and 16 are same
		driver.findElement(By.xpath("(//div/input)[2]")).sendKeys("kpritam@yahoo.com");
		
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Pritamkumar213");
		
		driver.findElement(By.id("exampleCheck1")).click();
		Assert.assertTrue(driver.findElement(By.id("exampleCheck1")).isSelected());
		
		WebElement staticDropdown = driver.findElement(By.id("exampleFormControlSelect1"));
		Select dropdown = new Select(staticDropdown);
		dropdown.selectByIndex(0);
		
		driver.findElement(By.xpath("(//input[@type='radio'])[1]")).click();
		
		driver.findElement(By.name("bday")).sendKeys("1998-05-29");
		
		driver.findElement(By.cssSelector("input[value='Submit']")).click();
		
		Thread.sleep(2000);
//		
//		System.out.println(driver.findElement(By.xpath("//div/strong")).getText());
		System.out.println(driver.findElement(By.xpath("//div/div[2]")).getText());
	}

}
