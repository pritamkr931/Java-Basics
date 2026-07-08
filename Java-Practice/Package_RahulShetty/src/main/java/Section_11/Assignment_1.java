package Section_11;

import org.openqa.selenium.By;
import java.util.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_1 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D://Pritam//Softwares//chromedriver-win64-149-54//chromedriver-win64//chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.xpath("//input[@id='checkBoxOption2']")).click();
		String str =driver.findElement(By.xpath("//label[@for='benz']")).getText();
		System.out.println(str);
		
		List<WebElement> dropdownlist = driver.findElements(By.xpath("//select[@id='dropdown-class-example']/option"));
	
		for(int i=0; i<dropdownlist.size(); i++)
		{
			if(dropdownlist.get(i).getText().equals(str)) {
				dropdownlist.get(i).click();
			}
		}
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys(str);
		driver.findElement(By.id("alertbtn")).click();
		String alert_str = driver.switchTo().alert().getText();
		System.out.println(alert_str);
		
		if(alert_str.contains(str)) {
			System.out.println(str + " is present");
		}
		driver.quit();
	}

}
