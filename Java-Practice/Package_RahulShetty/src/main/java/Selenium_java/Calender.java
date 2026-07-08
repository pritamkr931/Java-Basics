package Selenium_java;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Calender {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		//Calling methods of "Locators_Dropdowns" class
		Locators_Dropdowns dd = new Locators_Dropdowns();
		dd.DynamicDropdown(driver);
		driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();	

	}

}
