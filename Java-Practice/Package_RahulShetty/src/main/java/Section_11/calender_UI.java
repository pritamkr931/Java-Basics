package Section_11;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class calender_UI {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		String month ="6";
		String date = "15";
		String year = "2027";
		
		String[] expected_date = {month, date, year };
		
		driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).click();
		driver.findElement(By.xpath("//span[contains(@class,'react-calendar__navigation__label')]")).click();
		driver.findElement(By.xpath("//button[contains(@class,'react-calendar__navigation__label')]")).click();
		driver.findElement(By.xpath("//button[text()='" +year+ "']")).click();
		driver.findElements(By.tagName("abbr")).get(Integer.parseInt(month)-1).click();  //Integer.parseInt(month)- changing string to integer
		driver.findElement(By.xpath("//abbr[text()='" +date+ "']")).click();
		
		List<WebElement> actual_date = driver.findElements(By.cssSelector("input.react-date-picker__inputGroup__input"));
		
		for(int i=0; i< actual_date.size(); i++)
		{
			System.out.println(actual_date.get(i).getAttribute("value"));
			Assert.assertEquals(actual_date.get(i).getAttribute("value"), expected_date[i]);
		}
		driver.quit();
	}

}
