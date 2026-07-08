package Section_13;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.WebDriver;

public class handle_certificate {

	public static void main(String[] args) throws IOException {
		
		ChromeOptions option = new ChromeOptions();
//		FirefoxOptions option1 = new FirefoxOptions();
		option.setAcceptInsecureCerts(true);
		WebDriver driver = new ChromeDriver(option);
//		WebDriver driver1 = new FirefoxDriver(option1);
		driver.manage().window().maximize();
		
		driver.manage().deleteAllCookies();
		driver.get("https://expired.badssl.com/");
		System.out.println(driver.getTitle());
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("D://Pritam//Softwares//eclipse-java-2026-03-R-win32-x86_64//screenshot.png"));
		
	}

}
