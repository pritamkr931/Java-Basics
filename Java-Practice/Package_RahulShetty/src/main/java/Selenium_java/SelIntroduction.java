package Selenium_java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class SelIntroduction {

	public static void main(String[] args) {
		
//......................Invoking Browser..............................................
		// Chrome - ChromeDriver extension-> Methods call such as get, close, findElement, etc.
		// FireFox - FirefoxDriver extension-> Methods call such as get, close, findElement, etc.
		// Safari - SafariDriver extension-> Methods call such as get, close, findElement, etc.
		//WebDriver Interface -> Methods as get, close, findElement, etc.
		
		/*Calling ChromeDriver class methods
		ChromeDriver driver = new ChromeDriver();*/
		
		//Calling only those methods which is common in WebDriver Interface and ChromDriver Class
		// steps to invoke chrome driver //
		System.setProperty("webdriver.chrome.driver", "E:\\Pritam\\Softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		
		// steps to invoke firefox driver //
		//System.setProperty("webdriver.gecko.driver", "Path of gecko driver");
		//WebDriver driver =new FirefoxDriver();
		
		driver.get("https://www.yatra.com/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.quit();
	}
	

}
