package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	protected WebDriver driver;
	@BeforeMethod
	public void setup() {
		driver=new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://www.saucedemo.com");
		System.out.println("Successfully launched");
	}
	
	@AfterMethod
	public void teardown() {
		if(driver!=null) {
			driver.quit();
			System.out.println("Broswer closed succesfully");
		}
	}

}
