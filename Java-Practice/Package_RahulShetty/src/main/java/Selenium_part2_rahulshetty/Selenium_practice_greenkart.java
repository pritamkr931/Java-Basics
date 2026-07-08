package Selenium_part2_rahulshetty;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Selenium_practice_greenkart {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Pritam\\Softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");	
	AddToCartGeneric(driver);
	
	driver.manage().window().maximize();
	System.out.println(driver.getTitle());
	
	  driver.findElement(By.className("search-keyword")).sendKeys("Onion");
	  driver.findElement(By.className("search-button")).click();
	  Thread.sleep(2000); driver.findElement(By.className("increment")).click();
	  driver.findElement(By.linkText("+")).click();
	  driver.findElement(By.xpath("//div/button[.='ADD TO CART']")).click();
	  driver.findElement(By.cssSelector(".cart-icon")).click();
	  driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
	  driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
	  driver.findElement(By.cssSelector("button.promoBtn")).click();
	  Assert.assertTrue(driver.findElement(By.xpath("//span[text()='Code applied ..!']")).isDisplayed());
	  driver.findElement(By.xpath("//button[text()='Place Order']")).click();
	  driver.findElement(By.xpath("//option[text()='India']")).click();
	  driver.findElement(By.cssSelector("input.chkAgree")).click();
	  driver.findElement(By.xpath("//button[text()='Proceed']")).click();
	  Assert.assertTrue(driver.findElement(By.xpath("//span[text()='Code applied ..!']")).isDisplayed());

	}

	public static void AddToCartGeneric(WebDriver driver) {

		int j = 0;
		String[] items = { "Brocolli", "Cucumber", "Brinjal" };
		List<WebElement> list = driver.findElements(By.cssSelector("h4.product-name"));
		for (int i = 0; i < list.size(); i++) {
			String[] name = list.get(i).getText().split("-");
			String formattedname = name[0].trim();
			List<String> al = Arrays.asList(items);
			if (al.contains(formattedname)) {
				j++;
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();

				if (j == 4) {
					break;
				}

			}

		}
	}

}
