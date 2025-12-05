package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import stepdefinition.hooks;

public class truckPage {
	WebDriver driver;
	public truckPage(WebDriver driver) {
		this.driver=driver;
	}
	public static void selectMake(int m) {
		Select make=new Select(hooks.driver.findElement(By.id("make")));
		make.selectByIndex(m);
	}
	public static void enterEngineperformance(int  e) {
		String ep=e+"";
		hooks.driver.findElement(By.id("engineperformance")).sendKeys(ep);
	}
	public static void enterManufactordate(String d) {
		hooks.driver.findElement(By.id("dateofmanufacture")).sendKeys(d);
	}
	public static void selectNoofseat(String n) {
		Select seat=new Select(hooks.driver.findElement(By.id("numberofseats")));
		seat.selectByIndex(Integer.parseInt(n));
	}
	public static void selectFuel(String f) {
		Select fuel=new Select(hooks.driver.findElement(By.id("fuel")));
		fuel.selectByIndex(Integer.parseInt(f));
	}
	public static void enterPayload(String pl) {
		hooks.driver.findElement(By.id("payload")).sendKeys(pl);
	}
	public static void enterTotalweight(String tw) {
		hooks.driver.findElement(By.id("totalweight")).sendKeys(tw);
	}
	public static void enterListprice(String l) {
		hooks.driver.findElement(By.id("listprice")).sendKeys(l);
	}
	public static void enterLicenceplate(String lp) {
		hooks.driver.findElement(By.id("licenseplatenumber")).sendKeys(lp);
	}
	public static void enterAnnualmileage(String am) {
		hooks.driver.findElement(By.id("annualmileage")).sendKeys(am);
	}
	public static void clickENext() {
		hooks.driver.findElement(By.id("nextenterinsurantdata")).click();;
	}
	
}
