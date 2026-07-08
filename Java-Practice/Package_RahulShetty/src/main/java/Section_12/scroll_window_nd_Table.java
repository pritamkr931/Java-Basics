package Section_12;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class scroll_window_nd_Table {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
	
		js.executeScript("window.scrollBy(0, 500)");
		Thread.sleep(4000);
		js.executeScript("document.querySelector('.tableFixHead').scrollTop= 1500");
		
		List<WebElement> values= driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		int sum =0;
		for(int i =0; i< values.size(); i++)
		{
			sum = sum + Integer.parseInt(values.get(i).getText());
		}
		System.out.println(sum);
		
		int total = Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
		
		Assert.assertEquals(sum, total);
		
//		driver.close();
//		js.executeScript("document.querySelector('.table-display').scrollTop= 1500");
		
		List<WebElement> value = driver.findElements(By.cssSelector(".table-display td:nth-child(3)"));
		int sum1=0;
		
		for(int i=0; i<value.size(); i++)
		{
			sum1 = sum1 + Integer.parseInt(value.get(i).getText());
		}
		System.out.println(sum1);
	}

}