package Selenium_java;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Locators3 {

	public static void main(String[] args) {
	
		//System.setProperty("webdriver.chrome.driver", "D:\\Pritam\\Softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		WindowActivities(driver);
		// Sibling - Child to parent traverse
		System.out.println(driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).getText());
		
		System.out.println(driver.findElement(By.xpath("//header/div/button[1]/parent::div/button[2]")).getText());
		
		dropdown(driver);
	}
	
	public static void WindowActivities(WebDriver driver){
		driver.get("https://google.com/");
		driver.navigate().back();
	}
	
	public static void dropdown(WebDriver driver) {
		WebElement staticDropdown = driver.findElement(By.id("dropdown-class-example"));
		
		Select dropdown = new Select(staticDropdown);
		dropdown.selectByIndex(2);
		System.out.println(dropdown.getFirstSelectedOption().getText());
		dropdown.selectByValue("option1");
		System.out.println(dropdown.getFirstSelectedOption().getText());
		dropdown.selectByVisibleText("Option3");
		System.out.println(dropdown.getFirstSelectedOption().getText());
	}

}
