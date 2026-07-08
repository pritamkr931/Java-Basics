package Section_11;

//import java.util.Iterator;
//import java.util.Set;
import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice_ch_1 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D://Pritam//Softwares//chromedriver-win64-149-54//chromedriver-win64//chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.com/");
		
		driver.manage().window().maximize();
		Thread.sleep(5000);
		System.out.println(driver.findElements(By.tagName("a")).size());
		
		WebElement footdriver = driver.findElement(By.id("navFooter"));
		System.out.println(footdriver.findElements(By.tagName("a")).size());
		
		WebElement colmfooter_driver = footdriver.findElement(By.xpath(".//div/div/div[1]/ul"));
		System.out.println(colmfooter_driver.findElements(By.tagName("a")).size());
		
		for(int i=1; i<colmfooter_driver.findElements(By.tagName("a")).size(); i++)
		{
			String clickonLink = Keys.chord(Keys.CONTROL,Keys.ENTER);
			colmfooter_driver.findElements(By.tagName("a")).get(i).sendKeys(clickonLink);
			Thread.sleep(5000);
		}
		
		Set<String> windows = driver.getWindowHandles(); 
		Iterator<String> it = windows.iterator();
		
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}
	}

}
