import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Practice_sreene {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.sreenidhirajakrishnan.com/practice");
		
//		Section_1(driver);
		Practice_sreene ps = new Practice_sreene();
//		ps.Section_2(driver);
//		ps.Section_3(driver);
//		Section_4(driver);
	}
	
	public static void Section_1(WebDriver driver) {
		driver.findElement(By.id("text-input")).sendKeys("Pritam");
		driver.findElement(By.id("password-input")).sendKeys("pritam9821#");
		driver.findElement(By.xpath("//input[@data-testid='email-input']")).sendKeys("pritam@send.com");
		driver.findElement(By.id("phone-input")).sendKeys("7903597872");
		driver.findElement(By.id("textarea-input")).sendKeys("Myself Pritam Kumar. From Jharkhand");
		System.out.println(driver.findElement(By.xpath("//p[@data-testid= 'form-result']")).getText());
		driver.findElement(By.id("form-submit")).click();
		System.out.println(driver.findElement(By.xpath("//p[@data-testid= 'form-result']")).getText());
		Assert.assertEquals("Form submitted successfully", driver.findElement(By.xpath("//p[@data-testid='form-result']")).getText());
		driver.findElement(By.id("form-reset")).click();
		System.out.println(driver.findElement(By.xpath("//p[@data-testid= 'form-result']")).getText());
	}
	
	
	public void Section_2(WebDriver driver) {
		System.out.println(driver.findElement(By.xpath("//p[@data-testid= 'single-click-result']")).getText());
		driver.findElement(By.id("single-click-btn")).click();
		System.out.println(driver.findElement(By.xpath("//p[@data-testid= 'single-click-result']")).getText());
		System.out.println(driver.findElement(By.xpath("//p[@data-testid= 'double-click-result']")).getText());
//		driver.findElement(By.id("single-click-btn")).click().doubleClick();
		
		WebElement btn1 = driver.findElement(By.id("double-click-btn"));
		WebElement btn2 = driver.findElement(By.id("right-click-btn"));
		Actions action = new Actions(driver);
		action.doubleClick(btn1).perform();
		System.out.println(driver.findElement(By.xpath("//p[@data-testid= 'double-click-result']")).getText());
		
		System.out.println(driver.findElement(By.xpath("//p[@data-testid= 'right-click-result']")).getText());
		action.contextClick(btn2).perform();
		System.out.println(driver.findElement(By.xpath("//p[@data-testid= 'right-click-result']")).getText());
		
		WebElement btn3 = driver.findElement(By.id("disabled-btn"));
		if(!btn3.isEnabled())
		{
			System.out.println("Button is disabled");
		}
		else
		{
			System.out.println("Button is enabled");
		}
		
		driver.findElement(By.id("start-delay-btn")).click();
		System.out.println(driver.findElement(By.id("delayed-enable-btn")).getText());
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("delayed-enable-btn")));
		System.out.println(driver.findElement(By.id("delayed-enable-btn")).getText());
		
	}
	
	void Section_3(WebDriver driver) throws Exception {
		System.out.println(driver.findElements(By.className("practice-checkbox")).size());
		Assert.assertFalse(driver.findElement(By.id("select-all")).isSelected());
		driver.findElement(By.id("select-all")).click();
		Assert.assertTrue(driver.findElement(By.id("select-all")).isSelected());
		driver.findElement(By.id("select-all")).click();
		Thread.sleep(3000);
		
		Assert.assertFalse(driver.findElement(By.id("check-a")).isSelected());
		driver.findElement(By.id("check-a")).click();
		Assert.assertTrue(driver.findElement(By.id("check-a")).isSelected());
	}
	
	public static void Section_4(WebDriver driver) throws Exception {
		WebElement dropdown = driver.findElement(By.id("standard-select"));
		Select s = new Select(dropdown);
		
		s.selectByIndex(1);
		
//		WebElement multi_dropdown = driver.findElement(By.id("multi-select"));
//		Select s1 = new Select(multi_dropdown);
		WebElement java = driver.findElement(By.xpath("//option[@value='java']"));
		WebElement Python = driver.findElement(By.xpath("//option[@value='python']"));
		WebElement javascript = driver.findElement(By.xpath("//option[@value='javascript']"));
		Actions a = new Actions(driver);
		
		System.out.println(driver.findElement(By.xpath("//p[@data-testid= 'multi-select-result']")).getText());
		a.keyDown(Keys.CONTROL).click(java).click(Python).click(javascript).perform();
		System.out.println(driver.findElement(By.xpath("//p[@data-testid= 'multi-select-result']")).getText());
		
		System.out.println(driver.findElement(By.xpath("//p[@data-testid = 'custom-dropdown-result']")).getText());
		WebElement custom_dropdown = driver.findElement(By.id("custom-dropdown-toggle"));
		custom_dropdown.click();
		custom_dropdown.sendKeys("Alph");
		

		driver.findElement(By.xpath("//li[@data-testid = 'custom-option-alpha']")).click();
		System.out.println(driver.findElement(By.xpath("//p[@data-testid = 'custom-dropdown-result']")).getText());
		
		
		System.out.println(driver.findElement(By.xpath("//p[@data-testid = 'dynamic-select-result']")).getText());
		driver.findElement(By.id("dynamic-select")).sendKeys("Sele");
		Thread.sleep(2000);
		
		List <WebElement> options = driver.findElements(By.cssSelector("li[class ='ui-menu-item'] a"));
		for(WebElement option : options) {
			if(option.getText().equalsIgnoreCase("Selenium"))
			{
				option.click();
				break;
			}
		}
		System.out.println(driver.findElement(By.xpath("//p[@data-testid = 'dynamic-select-result']")).getText());
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(src,new File("D://Pritam//Softwares//eclipse-java-2026-03-R-win32-x86_64//eclipse//abc.png"));
		
		
	}
	
	
}
