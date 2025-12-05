package stepdefinition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import pageObject.homePage;

public class hooks {
	public static WebDriver driver;
	public static WebDriverWait wait;
	
	@Before
	public static void beforeTest() {
		driver=new ChromeDriver();
		driver.get("https://sampleapp.tricentis.com/101/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		wait=new WebDriverWait(driver,Duration.ofSeconds(50));
	}
	@Before("@automobile")
	public static void beforeautoMethoe() {
		homePage hp=new homePage(driver);
		hp.clickAotomobile();
	}
	@Before("@truck")
	public static void beforetruckMethoe() {
		homePage hp=new homePage(driver);
		hp.clickTruck();
	}
	@After
	public static void afterTest() {
		if(driver!=null) {
			driver.quit();
		}
	}
}
